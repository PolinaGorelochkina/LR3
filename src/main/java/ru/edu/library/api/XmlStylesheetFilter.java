package ru.edu.library.api;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

@Component
public class XmlStylesheetFilter extends OncePerRequestFilter {
    private static final String PI = "<?xml-stylesheet type=\"text/xsl\" href=\"/xsl/library.xsl\"?>\n";

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        BufferingResponse wrapped = new BufferingResponse(response);
        filterChain.doFilter(request, wrapped);
        byte[] body = wrapped.body();
        String contentType = wrapped.getContentType();
        if (body.length > 0 && contentType != null && contentType.toLowerCase().contains("xml")) {
            Charset charset;
            try { charset = Charset.forName(wrapped.getCharacterEncoding()); }
            catch (Exception ignored) { charset = StandardCharsets.UTF_8; }
            String xml = new String(body, charset);
            if (!xml.contains("<?xml-stylesheet")) {
                int declarationEnd = xml.startsWith("<?xml") ? xml.indexOf("?>") + 2 : 0;
                if (declarationEnd < 2) declarationEnd = 0;
                xml = xml.substring(0, declarationEnd) + (declarationEnd == 0 ? PI : "\n" + PI) + xml.substring(declarationEnd);
                body = xml.getBytes(charset);
            }
        }
        response.setContentLength(body.length);
        response.getOutputStream().write(body);
    }

    private static final class BufferingResponse extends HttpServletResponseWrapper {
        private final ByteArrayOutputStream buffer = new ByteArrayOutputStream();
        private ServletOutputStream output;
        private PrintWriter writer;
        BufferingResponse(HttpServletResponse response) { super(response); }
        @Override public ServletOutputStream getOutputStream() {
            if (writer != null) throw new IllegalStateException("Writer already obtained");
            if (output == null) output = new ServletOutputStream() {
                @Override public void write(int b) { buffer.write(b); }
                @Override public boolean isReady() { return true; }
                @Override public void setWriteListener(WriteListener listener) { }
            };
            return output;
        }
        @Override public PrintWriter getWriter() throws IOException {
            if (output != null) throw new IllegalStateException("Output stream already obtained");
            if (writer == null) writer = new PrintWriter(new OutputStreamWriter(buffer, getCharacterEncoding()));
            return writer;
        }
        byte[] body() throws IOException { if (writer != null) writer.flush(); return buffer.toByteArray(); }
    }
}
