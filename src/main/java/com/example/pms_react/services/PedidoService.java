package com.example.pms_react.services;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.pms_react.models.entities.DetallePedido;
import com.example.pms_react.models.entities.Pedido;
import com.example.pms_react.models.entities.Producto;
import com.example.pms_react.models.entities.Usuario;
import com.example.pms_react.repository.PedidoRepository;
import com.example.pms_react.repository.ProductoRepository;
import com.example.pms_react.repository.UsuarioRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Pedido> obtenerTodo(){
        return pedidoRepository.findAll();
    }

    public Pedido obtenerPorId(int id){
        return pedidoRepository.findById(id).orElse(null);
    }

    public List<Pedido> obtenerPorUsuario(int idUsuario){
        return pedidoRepository.findByUsuarioIdUsuario(idUsuario);
    }

    public Pedido guardar(Pedido pedido){
        Usuario usuario = usuarioRepository.findById(pedido.getUsuario().getIdUsuario()).orElse(null);
        if (usuario == null) {
            return null;
        }
        pedido.setUsuario(usuario);
        pedido.setFecha(LocalDate.now());

        int subtotal = 0;
        for (DetallePedido detalle : pedido.getDetalles()) {
            Producto producto = productoRepository.findById(detalle.getProducto().getIdProducto()).orElse(null);
            if (producto == null) {
                return null;
            }
            detalle.setProducto(producto);
            detalle.setPedido(pedido);
            detalle.setPrecioUnitario(producto.getPrecio());
            subtotal += producto.getPrecio() * detalle.getCantidad();
        }

        int descuento = calcularPorcentajeDescuento(usuario, pedido.getCodigoDescuento());
        int montoDescuento = (int) Math.round(subtotal * descuento / 100.0);

        pedido.setSubtotal(subtotal);
        pedido.setDescuento(descuento);
        pedido.setTotal(subtotal - montoDescuento);

        return pedidoRepository.save(pedido);
    }

    public Pedido actualizar(int id, Pedido pedido){
        Pedido existente = pedidoRepository.findById(id).orElse(null);
        if (existente == null) {
            return null;
        }
        existente.setFechaEnvio(pedido.getFechaEnvio());
        if (pedido.getComuna() != null) {
            existente.setComuna(pedido.getComuna());
        }
        if (pedido.getCalle() != null) {
            existente.setCalle(pedido.getCalle());
        }
        if (pedido.getNumero() != null) {
            existente.setNumero(pedido.getNumero());
        }
        return pedidoRepository.save(existente);
    }

    public boolean eliminar(int id){
        if (!pedidoRepository.existsById(id)) {
            return false;
        }
        pedidoRepository.deleteById(id);
        return true;
    }

    private int calcularPorcentajeDescuento(Usuario usuario, String codigoPedido) {
        if (usuario.getFechaNacimiento() != null) {
            int edad = Period.between(usuario.getFechaNacimiento(), LocalDate.now()).getYears();
            if (edad >= 50) {
                return 50;
            }
        }
        String codPedido = codigoPedido != null ? codigoPedido.trim().toUpperCase() : "";
        String codUsuario = usuario.getCodigoReferencia() != null ? usuario.getCodigoReferencia().trim().toUpperCase() : "";
        if ("FELICES50".equals(codPedido) || "FELICES50".equals(codUsuario)) {
            return 10;
        }
        return 0;
    }

}
