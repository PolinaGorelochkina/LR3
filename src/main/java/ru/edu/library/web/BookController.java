package ru.edu.library.web;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import ru.edu.library.data.Book;
import ru.edu.library.service.BookForm;
import ru.edu.library.service.BookService;

@Controller
@RequestMapping("/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("books", bookService.findAllBooks());
        return "books/list";
    }

    @GetMapping("/new")
    public String newBook(Model model) {
        model.addAttribute("bookForm", new BookForm());
        addAuthors(model);
        model.addAttribute("pageTitle", "Добавить книгу");
        model.addAttribute("formAction", "/books");
        return "books/form";
    }

    @PostMapping
    public String create(@Valid @ModelAttribute("bookForm") BookForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            addAuthors(model);
            model.addAttribute("pageTitle", "Добавить книгу");
            model.addAttribute("formAction", "/books");
            return "books/form";
        }
        bookService.createBook(form);
        redirect.addFlashAttribute("notice", "Книга добавлена.");
        return "redirect:/books";
    }

    @GetMapping("/{id}/edit")
    public String edit(@PathVariable Long id, Model model) {
        Book book = bookService.findBook(id);
        model.addAttribute("bookForm", new BookForm(
                book.getTitle(), book.getPublishedYear(), book.getAuthor().getId()));
        addAuthors(model);
        model.addAttribute("pageTitle", "Редактировать книгу");
        model.addAttribute("formAction", "/books/" + id);
        return "books/form";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("bookForm") BookForm form,
                         BindingResult result, Model model, RedirectAttributes redirect) {
        if (result.hasErrors()) {
            addAuthors(model);
            model.addAttribute("pageTitle", "Редактировать книгу");
            model.addAttribute("formAction", "/books/" + id);
            return "books/form";
        }
        bookService.updateBook(id, form);
        redirect.addFlashAttribute("notice", "Изменения сохранены.");
        return "redirect:/books";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirect) {
        bookService.deleteBook(id);
        redirect.addFlashAttribute("notice", "Книга удалена.");
        return "redirect:/books";
    }

    private void addAuthors(Model model) {
        model.addAttribute("authors", bookService.findAllAuthors());
    }
}
