/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package html2markdown.parser;

import java.util.List;

/**
 *
 * @author svinokot
 */
public interface Element<O> {
	List<Element> getChildren();
	String render(O options);
}
