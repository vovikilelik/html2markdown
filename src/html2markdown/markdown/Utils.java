/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.markdown;

import html2markdown.parser.Element;
import html2markdown.parser.Renderer;
import java.util.ArrayList;
import org.jsoup.nodes.Node;
import org.jsoup.select.NodeVisitor;

/**
 *
 * @author svinokot
 */
public class Utils {
	public static final String TEXT_NODE_NAME = "#text";
	
	/** TOTO: Заглушка */
	public static String decodeString(String text) {
		return text.replaceAll("(&[a-z,A-Z,#,0-9]*;)", " ");
	}
	
	public static String getInnerText(Node node) {
		if (isTextNode(node)) {
			return decodeString(node.toString());
		} else {
			StringBuilder buffer = new StringBuilder();
			
			node.traverse(new NodeVisitor() {
				@Override
				public void head(Node node, int depth) {
					if (isTextNode(node)) {
						buffer.append(node.toString());
					}
				}
			});
			
			return decodeString(buffer.toString());
		}
	}
	
	public static boolean isTextNode(Node node) {
		return node.normalName().equals(TEXT_NODE_NAME);
	}
	
	public static Iterable<Renderer.Entry> mapNodesToEntry(Element owner, Iterable<Node> children) {
		ArrayList<Renderer.Entry> entrys = new ArrayList<>();
		
		for (var child: children) {
			entrys.add(new Renderer.Entry(owner, child));
		}
		
		return entrys;
	}
}
