package kr.ac.kopo.janrendel11.Web_Project.controller;

import jakarta.servlet.http.HttpSession;
import kr.ac.kopo.janrendel11.Web_Project.dto.CartItem;
import kr.ac.kopo.janrendel11.Web_Project.entity.Item;
import kr.ac.kopo.janrendel11.Web_Project.entity.Member;
import kr.ac.kopo.janrendel11.Web_Project.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/cart")
@RequiredArgsConstructor
public class CartController {
    private final ItemRepository itemRepository;

    @PostMapping("/add")
    public String addToCart(@RequestParam Long itemId, @RequestParam String size, HttpSession session) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
            session.setAttribute("cart", cart);
        }
        
        final List<CartItem> finalCart = cart;
        itemRepository.findById(itemId).ifPresent(item -> {
            finalCart.add(new CartItem(item, size.toUpperCase()));
        });
        
        return "redirect:/cart/list";
    }

    @GetMapping("/list")
    public String cartList(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) cart = new ArrayList<>();
        
        int total = cart.stream().mapToInt(CartItem::getTotalPrice).sum();
        
        model.addAttribute("cart", cart);
        model.addAttribute("total", total);
        return "cartList";
    }
    
    @GetMapping("/order")
    public String order(HttpSession session, Model model) {
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        Member member = (Member) session.getAttribute("loginMember");
        
        if (cart == null || cart.isEmpty()) {
            return "redirect:/cart/list";
        }
        
        int total = cart.stream().mapToInt(CartItem::getTotalPrice).sum();
        
        model.addAttribute("orderItems", new ArrayList<>(cart));
        model.addAttribute("total", total);
        model.addAttribute("orderDate", LocalDateTime.now());
        model.addAttribute("orderMember", member);

        session.removeAttribute("cart");
        
        return "receipt";
    }
    
    @GetMapping("/clear")
    public String clearCart(HttpSession session) {
        session.removeAttribute("cart");
        return "redirect:/cart/list";
    }
}
