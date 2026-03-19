/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown.elements;

import html2markdown.markdown.MarkdownRenderer;

/**
 *
 * @author svinokot
 */
public class HeaderElement extends TextElement {
	protected final int level;

	public HeaderElement(String value, int level) {
		super(value);
		this.level = level;
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		var heaserLevels = options.getHeaderLevels();
		
		String indent = -1 < level && level < heaserLevels.length ? heaserLevels[level] : "";
		return indent.isEmpty()
			? String.format("%1s%2s", value.trim(), options.getBlockMargin())
			: String.format("%1s%2s%3s", indent, value.trim(), options.getBlockMargin());
	}
}
