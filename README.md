# Examples

```java
// Парсинг из HTML
Markdown markdown = Markdown.fromHtml("<p>HTML <b>BOLD</b> Text</p>");

// Преобразование в маркдаун
System.out.println(markdown.toString());

// Преобразование в простой текст
System.out.println(markdown.toString(MarkdownRenderer.Options.getSimpleTextOptions()));
```

