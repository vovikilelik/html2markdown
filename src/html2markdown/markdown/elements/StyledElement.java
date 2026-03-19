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
public class StyledElement extends MarkdownElement {
	
	protected final String tag;
	
	public StyledElement(String tag) {
		super("#styled");
		this.tag = tag;
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		var children = this.getChildren();
		
		if (children.isEmpty()) {
			return "";
		}
		
		StringBuilder result = new StringBuilder(256);
		
		if (options.isRenderStyledElements()) {
			result.append(tag);
		}
		
		for (var child: children) {
			result.append(child.render(options));
		}
		
		if (options.isRenderStyledElements()) {
			result.append(tag);
		}
		
		return result.toString();
	}
}
