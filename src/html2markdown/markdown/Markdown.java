/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown;

import html2markdown.parser.Parser;
import html2markdown.parser.Renderer;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import html2markdown.parser.Element;

/**
 *
 * @author svinokot
 */
public class Markdown {
	
	private final Document document;

	public Markdown(Document document) {
		this.document = document;
	}

	public Iterable<Element> render(Renderer renderer) {
		var tree = Parser.parse(
			renderer,
			MarkdownRenderer.getRootElement(document)
		);
		
		return tree;
	}

	public String toString(MarkdownRenderer.Options options) {
		Iterable<Element> lines = this.render(new MarkdownRenderer());
		
		StringBuilder result = new StringBuilder();
		
		for (var line: lines) {
			result.append(line.render(options));
		}
		
		return result.toString().trim();
	}

	@Override
	public String toString() {
		return this.toString(new MarkdownRenderer.Options());
	}

	public static Markdown fromHtml(String html) {
		return new Markdown(Jsoup.parse(html));
	}
	
	public static class MarkdownDocument {
		
	}
}
