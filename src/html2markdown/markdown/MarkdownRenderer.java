/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown;

import html2markdown.markdown.elements.HeaderElement;
import html2markdown.markdown.elements.LinkElement;
import html2markdown.markdown.elements.ListItemElement;
import html2markdown.markdown.elements.OrderedListElement;
import html2markdown.markdown.elements.ParagraphElement;
import html2markdown.markdown.elements.StyledElement;
import html2markdown.markdown.elements.TextElement;
import html2markdown.markdown.elements.UnknownElement;
import html2markdown.markdown.elements.UnorderedListElement;
import html2markdown.parser.Renderer;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.nodes.Node;

/**
 *
 * @author svinokot
 */
public class MarkdownRenderer implements Renderer {
	
	// public static final String[] INLINE_NODE_NAMES = new String[] {"a", "abbr", "acronym", "b", "bdo", "big", "br", "button", "cite", "code", "dfn", "em", "i", "img", "input", "kbd", "label", "map", "object", "output", "q", "samp", "cript", "select", "small", "span", "strong", "sub", "sup", "textarea", "time", "tt", "var"};

	@Override
	public RenderResult render(Node htmlNode) {
		switch (htmlNode.normalName()) {
			case "br" -> {
				return new RenderResult(new TextElement("\n"), null);
			}
			case "#text" -> {
				return new RenderResult(new TextElement(Utils.getInnerText(htmlNode)), null);
			}
			case "ul" -> {
				MarkdownElement element = new UnorderedListElement();
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "ol" -> {
				MarkdownElement element = new OrderedListElement();
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "li" -> {
				MarkdownElement element = new ListItemElement();
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "p" -> {
				MarkdownElement element = new ParagraphElement();
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "em", "i" -> {
				MarkdownElement element = new StyledElement("*");
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "strong", "b" -> {
				MarkdownElement element = new StyledElement("**");
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "strike", "s" -> {
				MarkdownElement element = new StyledElement("~~");
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "u" -> {
				MarkdownElement element = new StyledElement("");
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
			case "h1" -> {
				return new RenderResult(new HeaderElement(Utils.getInnerText(htmlNode), 1), null);
			}
			case "h2" -> {
				return new RenderResult(new HeaderElement(Utils.getInnerText(htmlNode), 2), null);
			}
			case "h3" -> {
				return new RenderResult(new HeaderElement(Utils.getInnerText(htmlNode), 3), null);
			}
			case "h4" -> {
				return new RenderResult(new HeaderElement(Utils.getInnerText(htmlNode), 4), null);
			}
			case "h5" -> {
				return new RenderResult(new HeaderElement(Utils.getInnerText(htmlNode), 5), null);
			}
			case "a" -> {
				return new RenderResult(new LinkElement(Utils.getInnerText(htmlNode), htmlNode.attributes().get("href")), null);
			}
			default -> {
				MarkdownElement element = new UnknownElement();
				
				return new RenderResult(
					element,
					Utils.mapNodesToEntry(element, getChildren(htmlNode))
				);
			}
		}
	}

	@Override
	public Iterable<Node> getChildren(Node parent) {
		return parent.childNodes().stream()
			.filter(node -> Utils.isTextNode(node) ? node.nodeValue().trim().length() > 0 : true)
			.toList();
	}
	
	public static Element getRootElement(Document document) {
		return document.body();
	}
	
	public static class Options {
		protected String blockMargin = "\n\n";
		protected String[] headerLevels = new String[] { "", "# ", "## ", "### ", "#### ", "##### " };
		protected boolean renderLinks = true;
		protected boolean renderStyledElements = true;

		public Options() {}

		public String getBlockMargin() {
			return blockMargin;
		}

		public Options getBlockMargin(String value) {
			blockMargin = value;
			return this;
		}
		
		public String[] getHeaderLevels() {
			return headerLevels;
		}

		public Options setHeaderLevels(String[] headerLevels) {
			this.headerLevels = headerLevels;
			return this;
		}

		public boolean isRenderLinks() {
			return renderLinks;
		}

		public Options setRenderLinks(boolean renderLinks) {
			this.renderLinks = renderLinks;
			return this;
		}
		
		public static Options getSimpleTextOptions() {
			return new Options().setHeaderLevels(new String[0]).setRenderLinks(false).setRenderStyledElements(false);
		}

		public boolean isRenderStyledElements() {
			return renderStyledElements;
		}

		public Options setRenderStyledElements(boolean renderStyledElements) {
			this.renderStyledElements = renderStyledElements;
			return this;
		}
	}
}

