<?xml version="1.0" encoding="UTF-8"?>
<xsl:stylesheet version="1.0" xmlns:xsl="http://www.w3.org/1999/XSL/Transform">
  <xsl:output method="html" encoding="UTF-8" indent="yes"/>
  <xsl:template match="/books">
    <html lang="ru"><head><meta charset="UTF-8"/><meta name="viewport" content="width=device-width, initial-scale=1"/><title>Каталог книг</title><link rel="stylesheet" href="/style.css"/></head><body><main class="container"><header class="topbar"><div><p class="eyebrow">REST API · XML + XSLT</p><h1>Каталог книг</h1></div><nav><a class="button primary" href="/api/books">XML книг</a><a class="button" href="/api/authors">Авторы</a></nav></header><section class="panel"><table><thead><tr><th>Название</th><th>Год</th><th>Автор</th></tr></thead><tbody><xsl:for-each select="book"><tr><td class="book-title"><a href="{@href}"><xsl:value-of select="title"/></a></td><td><xsl:value-of select="publishedYear"/></td><td><a href="{author/@href}"><xsl:value-of select="author/name"/></a></td></tr></xsl:for-each></tbody></table><p>Откройте JSON через заголовок Accept: application/json. CRUD доступен через REST API.</p></section></main></body></html>
  </xsl:template>
  <xsl:template match="/book">
    <html lang="ru"><head><meta charset="UTF-8"/><meta name="viewport" content="width=device-width, initial-scale=1"/><title><xsl:value-of select="title"/></title><link rel="stylesheet" href="/style.css"/></head><body><main class="container narrow"><header class="topbar"><div><p class="eyebrow">Карточка книги</p><h1><xsl:value-of select="title"/></h1></div><a class="button" href="/api/books">К списку книг</a></header><section class="panel"><p><strong>Год издания:</strong> <xsl:value-of select="publishedYear"/></p><p><strong>Автор:</strong> <a href="{author/@href}"><xsl:value-of select="author/name"/></a></p><p><a class="button" href="{author/@booksHref}">Книги этого автора</a></p><code><xsl:value-of select="@href"/></code></section></main></body></html>
  </xsl:template>
  <xsl:template match="/authors">
    <html lang="ru"><head><meta charset="UTF-8"/><meta name="viewport" content="width=device-width, initial-scale=1"/><title>Авторы</title><link rel="stylesheet" href="/style.css"/></head><body><main class="container narrow"><header class="topbar"><div><p class="eyebrow">REST API · XML + XSLT</p><h1>Авторы</h1></div><a class="button" href="/api/books">Каталог книг</a></header><section class="panel"><ul><xsl:for-each select="author"><li><a href="{@href}"><xsl:value-of select="name"/></a> · <a href="{@booksHref}">книги автора</a></li></xsl:for-each></ul></section></main></body></html>
  </xsl:template>
  <xsl:template match="/author">
    <html lang="ru"><head><meta charset="UTF-8"/><meta name="viewport" content="width=device-width, initial-scale=1"/><title><xsl:value-of select="name"/></title><link rel="stylesheet" href="/style.css"/></head><body><main class="container narrow"><header class="topbar"><div><p class="eyebrow">Карточка автора</p><h1><xsl:value-of select="name"/></h1></div><a class="button" href="/api/authors">К списку авторов</a></header><section class="panel"><h2>Книги</h2><ul><xsl:for-each select="books/book"><li><a href="{@href}"><xsl:value-of select="title"/></a></li></xsl:for-each></ul><a class="button" href="{/author/@booksHref}">Открыть список книг автора</a></section></main></body></html>
  </xsl:template>
</xsl:stylesheet>



