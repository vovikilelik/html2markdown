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
public class LinkElement extends TextElement {
	protected final String url;

	public LinkElement(String value, String url) {
		super(value, "a");
		this.url = url;
	}

	@Override
	public String render(MarkdownRenderer.Options options) {
		return options.isRenderLinks() ? String.format("[%1s](%2s)", value, url) : value;
	}
}
