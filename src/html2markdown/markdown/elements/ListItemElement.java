/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown.elements;

import html2markdown.markdown.MarkdownElement;
import html2markdown.markdown.MarkdownRenderer;

/**
 *
 * @author svinokot
 */
public class ListItemElement extends MarkdownElement {
	public ListItemElement() {
		super("li");
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		StringBuilder result = new StringBuilder(128);
		
		for (var child: this.getChildren()) {
			result.append(child.render(options));
		}
		
		return result.toString();
	}
}
