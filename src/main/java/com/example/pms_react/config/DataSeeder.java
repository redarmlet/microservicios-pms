package com.example.pms_react.config;

import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.example.pms_react.models.entities.Categoria;
import com.example.pms_react.models.entities.Producto;
import com.example.pms_react.models.entities.Usuario;
import com.example.pms_react.repository.CategoriaRepository;
import com.example.pms_react.repository.ProductoRepository;
import com.example.pms_react.repository.UsuarioRepository;

@Component
public class DataSeeder implements CommandLineRunner {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        cargarCategorias();
        cargarProductos();
        cargarUsuarios();
    }

    private void cargarCategorias() {
        if (categoriaRepository.count() > 0) {
            return;
        }
        guardarCategoria("Tortas_cuadradas", "Tortas Cuadradas");
        guardarCategoria("Tortas_circulares", "Tortas Circulares");
        guardarCategoria("Postres_individuales", "Postres Individuales");
        guardarCategoria("Postres_sin_azucar", "Productos Sin Azúcar");
        guardarCategoria("Pasteleria_tradicional", "Pastelería Tradicional");
        guardarCategoria("Producto_sin_gluten", "Productos Sin Gluten");
        guardarCategoria("Producto_vegano", "Productos Veganos");
        guardarCategoria("Tortas_especiales", "Tortas Especiales");
    }

    private void guardarCategoria(String codigo, String nombre) {
        Categoria c = new Categoria();
        c.setCodigo(codigo);
        c.setNombreCategoria(nombre);
        categoriaRepository.save(c);
    }

    private void cargarProductos() {
        if (productoRepository.count() > 0) {
            return;
        }
        guardarProducto("TC001", "Tortas_cuadradas", "Torta Cuadrada de Chocolate", "/img/pasteles/TC001.png", 45000,
                "Deliciosa torta de chocolate con capas de ganache y un toque de avellanas. Personalizable con mensajes especiales.", true);
        guardarProducto("TC002", "Tortas_cuadradas", "Torta Cuadrada de Frutas", "/img/pasteles/TC002.png", 50000,
                "Una mezcla de frutas frescas y crema chantilly sobre un suave bizcocho de vainilla, ideal para celebraciones.", true);
        guardarProducto("TT001", "Tortas_circulares", "Torta Circular de Vainilla", "/img/pasteles/TT001.png", 40000,
                "Bizcocho de vainilla clásico relleno con crema pastelera y cubierto con un glaseado dulce, perfecto para cualquier ocasión.", true);
        guardarProducto("TT002", "Tortas_circulares", "Torta Circular de Manjar", "/img/pasteles/TT002.png", 42000,
                "Torta tradicional chilena con manjar y nueces, un deleite para los amantes de los sabores dulces y clásicos.", true);
        guardarProducto("PI001", "Postres_individuales", "Mousse de Chocolate", "/img/pasteles/PI001.png", 5000,
                "Postre individual cremoso y suave, hecho con chocolate de alta calidad, ideal para los amantes del chocolate.", false);
        guardarProducto("PI002", "Postres_individuales", "Tiramisú Clásico", "/img/pasteles/PI002.png", 5500,
                "Un postre italiano individual con capas de café, mascarpone y cacao, perfecto para finalizar cualquier comida.", false);
        guardarProducto("PSA001", "Postres_sin_azucar", "Torta Sin Azúcar de Naranja", "/img/pasteles/PSA001.png", 48000,
                "Torta ligera y deliciosa, endulzada naturalmente, ideal para quienes buscan opciones más saludables.", true);
        guardarProducto("PSA002", "Postres_sin_azucar", "Cheesecake Sin Azúcar", "/img/pasteles/PSA002.png", 47000,
                "Suave y cremoso, este cheesecake es una opción perfecta para disfrutar sin culpa.", false);
        guardarProducto("PT001", "Pasteleria_tradicional", "Empanada de Manzana", "/img/pasteles/PT001.png", 3000,
                "Pastelería tradicional rellena de manzanas especiadas, perfecta para un dulce desayuno o merienda.", false);
        guardarProducto("PT002", "Pasteleria_tradicional", "Tarta de Santiago", "/img/pasteles/PT002.png", 6000,
                "Tradicional tarta española hecha con almendras, azúcar, y huevos, una delicia para los amantes de los postres clásicos.", false);
        guardarProducto("PG001", "Producto_sin_gluten", "Brownie Sin Gluten", "/img/pasteles/PG001.png", 4000,
                "Rico y denso, este brownie es perfecto para quienes necesitan evitar el gluten sin sacrificar el sabor.", false);
        guardarProducto("PG002", "Producto_sin_gluten", "Pan Sin Gluten", "/img/pasteles/PG002.png", 3500,
                "Suave y esponjoso, ideal para sándwiches o para acompañar cualquier comida.", false);
        guardarProducto("PV001", "Producto_vegano", "Torta Vegana de Chocolate", "/img/pasteles/PV001.png", 50000,
                "Torta de chocolate húmeda y deliciosa, hecha sin productos de origen animal, perfecta para veganos.", true);
        guardarProducto("PV002", "Producto_vegano", "Galletas Veganas de Avena", "/img/pasteles/PV002.png", 4500,
                "Crujientes y sabrosas, estas galletas son una excelente opción para un snack saludable y vegano.", false);
        guardarProducto("TE001", "Tortas_especiales", "Torta Especial de Cumpleaños", "/img/pasteles/TE001.png", 55000,
                "Diseñada especialmente para celebraciones, personalizable con decoraciones y mensajes únicos.", true);
        guardarProducto("TE002", "Tortas_especiales", "Torta Especial de Boda", "/img/pasteles/TE002.png", 60000,
                "Elegante y deliciosa, esta torta está diseñada para ser el centro de atención en cualquier boda.", true);
    }

    private void guardarProducto(String codigo, String codigoCategoria, String titulo, String imagen,
                                 int precio, String descripcion, boolean permiteMensaje) {
        Categoria categoria = categoriaRepository.findByCodigo(codigoCategoria).orElse(null);
        if (categoria == null) {
            return;
        }
        Producto p = new Producto();
        p.setCodigo(codigo);
        p.setCategoria(categoria);
        p.setTitulo(titulo);
        p.setImagen(imagen);
        p.setPrecio(precio);
        p.setDescripcion(descripcion);
        p.setPermiteMensaje(permiteMensaje);
        productoRepository.save(p);
    }

    private void cargarUsuarios() {
        if (usuarioRepository.count() > 0) {
            return;
        }
        guardarUsuario("admin", "Administrador", "Sistema", "admin@milsabores.cl", "admin1234",
                LocalDate.of(1980, 1, 1), "Santiago", "Av. Principal", "100", "", LocalDate.of(2024, 1, 1));
        guardarUsuario("cliente", "María", "González", "maria@ejemplo.cl", "cliente123",
                LocalDate.of(1965, 3, 15), "Providencia", "Av. Providencia", "1234", "FELICES50", LocalDate.of(2024, 6, 1));
        guardarUsuario("cliente", "Pedro", "Ramírez", "pedro.ramirez@duocuc.cl", "duoc2024",
                LocalDate.of(2001, 9, 5), "Ñuñoa", "Gran Avenida", "567", "", LocalDate.of(2024, 8, 1));
    }

    private void guardarUsuario(String tipo, String nombre, String apellido, String correo, String password,
                                LocalDate fechaNacimiento, String comuna, String calle, String numero,
                                String codigoReferencia, LocalDate fechaRegistro) {
        Usuario u = new Usuario();
        u.setTipo(tipo);
        u.setNombre(nombre);
        u.setApellido(apellido);
        u.setCorreo(correo);
        u.setPassword(passwordEncoder.encode(password));
        u.setFechaNacimiento(fechaNacimiento);
        u.setComuna(comuna);
        u.setCalle(calle);
        u.setNumero(numero);
        u.setCodigoReferencia(codigoReferencia);
        u.setFechaRegistro(fechaRegistro);
        usuarioRepository.save(u);
    }

}
