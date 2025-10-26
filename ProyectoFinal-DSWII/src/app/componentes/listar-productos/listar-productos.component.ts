import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Producto } from '../../models/producto';
import { ProductoService } from '../../services/producto.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-listar-productos',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './listar-productos.component.html',
  styleUrl: './listar-productos.component.css'
})
export class ListarProductosComponent {

  productos: Producto[] = [];
  productosOriginales: Producto[] = [];
  precioSeleccionado: number = 0;

  constructor(private productoService: ProductoService, private router: Router) {}

  ngOnInit(): void {
    this.cargarProductos();
  }

  cargarProductos(): void {
    this.productoService.getAllProductos().subscribe(data => {
      this.productos = data;
      this.productosOriginales = data;
    });
  }

  irAregistrarProducto(): void {
    this.router.navigate(['/registroProducto']);
  }

  irAactualizarProducto(id: number): void {
    this.router.navigate(['/actualizarProducto', id]);
  }

  eliminarProducto(id: number): void {
    if (confirm('¿Estás seguro de que deseas eliminar este producto?')) {
      this.productoService.eliminarProducto(id).subscribe({
        next: (mensaje) => {
          console.log(mensaje);
          this.cargarProductos();
        },
        error: (err) => {
          console.error('Error al eliminar el producto:', err);
        }
      });
    }
  }

  filtrarProductos(): void {
    if (this.precioSeleccionado > 0) {
      this.productos = this.productosOriginales.filter(p => p.precioProducto > this.precioSeleccionado);
    } else {
      this.productos = [...this.productosOriginales];
    }
  }

  limpiarFiltros(): void {
    this.precioSeleccionado = 0;
    this.productos = [...this.productosOriginales];
  }
}
