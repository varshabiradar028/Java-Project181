package com.varsha;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

public class WishlistServlet extends HttpServlet {

protected void doPost(HttpServletRequest request,
HttpServletResponse response)

throws ServletException, IOException {

response.setContentType("text/html");

PrintWriter out = response.getWriter();

HttpSession session = request.getSession();

ArrayList<String> wishlist =
(ArrayList<String>)session.getAttribute("wishlist");

if(wishlist == null){

wishlist = new ArrayList<String>();
}

String action = request.getParameter("action");

if(action.equals("clear")){

session.removeAttribute("wishlist");

wishlist.clear();
}

else{

String item = request.getParameter("item");

if(item != null && !item.trim().isEmpty()){

wishlist.add(item);

session.setAttribute("wishlist", wishlist);
}
}

out.println("<html>");
out.println("<body style='font-family:Arial;text-align:center;'>");

out.println("<h2>Your Wishlist</h2>");

if(wishlist.size()==0){

out.println("<h3>Wishlist Empty</h3>");
}

else{

out.println("<ol>");

for(String item : wishlist){

out.println("<li>"+item+"</li>");
}

out.println("</ol>");

out.println("<h3>Total Items : "
+ wishlist.size() + "</h3>");
}

out.println("<br>");

out.println("<a href='index.html'>");

out.println("<button>Add More</button>");

out.println("</a>");

out.println("</body>");
out.println("</html>");
}
}