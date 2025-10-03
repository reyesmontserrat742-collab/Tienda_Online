package com.ipn.upiit.Tienda_Online.controller;

import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.ipn.upiit.Tienda_Online.model.Producto;
import com.ipn.upiit.Tienda_Online.repository.ProductoRepository;
import com.ipn.upiit.Tienda_Online.repository.CategoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepo;

    @Autowired
    private CategoriaRepository categoriaRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("productos", productoRepo.findAll());
        return "producto/producto-list";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("producto", new Producto());
        model.addAttribute("categorias", categoriaRepo.findAll());
        return "producto/producto-form";
    }

  @PostMapping
public String guardar(@ModelAttribute Producto producto,
                      @RequestParam("categoriaId") Long categoriaId) {
    producto.setCategoria(categoriaRepo.findById(categoriaId).orElse(null));
    productoRepo.save(producto);
    return "redirect:/productos";
}


    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("producto", productoRepo.findById(id).orElse(null));
        model.addAttribute("categorias", categoriaRepo.findAll());
        return "producto/producto-form";
    }

@GetMapping("/eliminar/{id}")
public String eliminar(@PathVariable Long id, RedirectAttributes redirectAttrs) {
    productoRepo.deleteById(id);
    redirectAttrs.addFlashAttribute("mensaje", "🗑️ Producto eliminado correctamente.");
    redirectAttrs.addFlashAttribute("clase", "danger");
    return "redirect:/productos";
}



@GetMapping("/{id}")
public String verProducto(@PathVariable Long id, Model model) {
    model.addAttribute("producto", productoRepo.findById(id).orElse(null));
    return "producto/producto-detalle";
}



    @GetMapping("/categoria/{id}")
public String listarPorCategoria(@PathVariable Long id, Model model) {
    model.addAttribute("productos", productoRepo.findAll()
        .stream()
        .filter(p -> p.getCategoria() != null && p.getCategoria().getId().equals(id))
        .toList());
    model.addAttribute("categorias", categoriaRepo.findAll());
    return "producto/producto-list";
}

}
