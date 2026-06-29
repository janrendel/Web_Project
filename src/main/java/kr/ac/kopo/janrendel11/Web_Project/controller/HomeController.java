package kr.ac.kopo.janrendel11.Web_Project.controller;

import kr.ac.kopo.janrendel11.Web_Project.entity.Item;
import kr.ac.kopo.janrendel11.Web_Project.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import jakarta.annotation.PostConstruct;
import java.util.List;

@Controller
@RequiredArgsConstructor
public class HomeController {
    private final ItemRepository itemRepository;

    @PostConstruct
    public void init() {
        if(itemRepository.count() == 0) {
            Item item1 = new Item();
            item1.setName("001");
            item1.setPrice(29000);
            item1.setImage("001-0.jpg");
            itemRepository.save(item1);

            Item item2 = new Item();
            item2.setName("002");
            item2.setPrice(29000);
            item2.setImage("002-0.jpg");
            itemRepository.save(item2);

            Item item3 = new Item();
            item3.setName("003");
            item3.setPrice(29000);
            item3.setImage("003-0.jpg");
            itemRepository.save(item3);

            Item item4 = new Item();
            item4.setName("004");
            item4.setPrice(29000);
            item4.setImage("004-0.jpg");
            itemRepository.save(item4);
        }
    }

    @GetMapping("/")
    public String home(Model model) {
        List<Item> items = itemRepository.findAll();
        model.addAttribute("items", items);
        return "index";
    }

    @GetMapping("/item/{id}")
    public String itemDetail(@PathVariable Long id, Model model) {
        return itemRepository.findById(id).map(item -> {
            model.addAttribute("item", item);
            return item.getName();
        }).orElse("redirect:/");
    }
}
