/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package html2markdown;

import html2markdown.markdown.Markdown;
import html2markdown.markdown.MarkdownRenderer;

/**
 *
 * @author svinokot
 */
public class Html2markdown {

	/**
	 * @param args the command line arguments
	 */
	public static void main(String[] args) {
		// Парсинг из HTML
		Markdown markdown = Markdown.fromHtml("<p>HTML <b>BOLD</b> Text</p>");
		
		// Преобразование в маркдаун
		System.out.println(markdown.toString());
		
		// Преобразование в простой текст
		System.out.println(markdown.toString(MarkdownRenderer.Options.getSimpleTextOptions()));
	}
}
