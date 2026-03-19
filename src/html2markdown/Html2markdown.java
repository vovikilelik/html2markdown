/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package html2markdown;

import html2markdown.markdown.Markdown;
import html2markdown.markdown.MarkdownRenderer;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

/**
 *
 * @author svinokot
 */
public class Html2markdown {
	
	private static String loadTest() throws IOException {
		List<String> allLines = Files.readAllLines(Path.of("/home/svinokot/test.html"));

		String merged = "";
		for (var l: allLines) {
			merged += l;
		}
		
		return merged;
	}
	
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
