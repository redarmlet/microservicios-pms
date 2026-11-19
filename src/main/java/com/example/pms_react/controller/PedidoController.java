package com.example.pms_react.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pms_react.models.entities.Pedido;
import com.example.pms_react.services.PedidoService;

@CrossOrigin(origins = "*")
@RequestMapping("/api/pedido")
@RestController
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    @GetMapping("")
    public List<Pedido> obtenerTodosLosPedidos(){
        return pedidoService.obtenerTodo();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pedido> obtenerPedidoPorId(@PathVariable int id){
        Pedido pedido = pedidoService.obtenerPorId(id);
        if (pedido == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(pedido);
    }

    @GetMapping("/usuario/{idUsuario}")
    public List<Pedido> obtenerPedidosPorUsuario(@PathVariable int idUsuario){
        return pedidoService.obtenerPorUsuario(idUsuario);
    }

    @PostMapping("")
    public ResponseEntity<Pedido> crearPedido(@RequestBody Pedido pedido){
        Pedido creado = pedidoService.guardar(pedido);
        if (creado == null) {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pedido> actualizarPedido(@PathVariable int id, @RequestBody Pedido pedido){
        Pedido actualizado = pedidoService.actualizar(id, pedido);
        if (actualizado == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPedido(@PathVariable int id){
        if (!pedidoService.eliminar(id)) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.noContent().build();
    }

}
