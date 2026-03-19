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
public class OrderedListElement extends MarkdownElement {

	public OrderedListElement() {
		super("ol");
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		StringBuilder result = new StringBuilder(256);
		
		int increment = 1;
		
		for (var child: this.getChildren()) {
			if (!result.isEmpty()) {
				result.append('\n');
			}
			
			result.append(increment++);
			result.append(". ");
			result.append(child.render(options).trim());
		}
		
		result.append(options.getBlockMargin());
		
		return result.toString();
	}
}
