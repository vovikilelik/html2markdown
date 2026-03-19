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
public class ParagraphElement extends MarkdownElement {
	
	public ParagraphElement() {
		super("p");
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		var children = this.getChildren();
		
		if (children.isEmpty()) {
			return "";
		}
		
		StringBuilder result = new StringBuilder(256);
		
		for (var child: children) {
			result.append(child.render(options));
		}
		
		result.append(options.getBlockMargin());
		
		return result.toString();
	}
}
