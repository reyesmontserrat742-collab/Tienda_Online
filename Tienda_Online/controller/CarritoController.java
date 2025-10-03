package com.ipn.upiit.Tienda_Online.controller;

import com.ipn.upiit.Tienda_Online.model.CarritoItem;
import com.ipn.upiit.Tienda_Online.model.Producto;
import com.ipn.upiit.Tienda_Online.repository.ProductoRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/carrito")
public class CarritoController {

    @Autowired
    private ProductoRepository productoRepo;

    @GetMapping
    public String verCarrito(HttpSession session, Model model) {
        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");
        if (carrito == null) carrito = new ArrayList<>();

        double total = carrito.stream().mapToDouble(CarritoItem::getSubtotal).sum();

        model.addAttribute("carrito", carrito);
        model.addAttribute("total", total);
        return "carrito";
    }

    @GetMapping("/agregar/{id}")
    public String agregar(@PathVariable Long id, HttpSession session) {
        Producto producto = productoRepo.findById(id).orElse(null);
        if (producto == null) return "redirect:/productos";

        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");
        if (carrito == null) carrito = new ArrayList<>();

        // Ver si ya existe en el carrito
        boolean existe = false;
        for (CarritoItem item : carrito) {
            if (item.getProducto().getId().equals(id)) {
                item.setCantidad(item.getCantidad() + 1);
                existe = true;
                break;
            }
        }
        if (!existe) carrito.add(new CarritoItem(producto, 1));

        session.setAttribute("carrito", carrito);
        return "redirect:/carrito";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, HttpSession session) {
        List<CarritoItem> carrito = (List<CarritoItem>) session.getAttribute("carrito");
        if (carrito != null) {
            carrito.removeIf(item -> item.getProducto().getId().equals(id));
            session.setAttribute("carrito", carrito);
        }
        return "redirect:/carrito";
    }

    @GetMapping("/vaciar")
    public String vaciar(HttpSession session) {
        session.removeAttribute("carrito");
        return "redirect:/carrito";
    }
}
