import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Producto } from '../../models/producto';
import { ProductoService } from '../../services/producto.service';
import { Router } from '@angular/router';
import { FormsModule } from '@angular/forms';

@Component({
  selector: 'app-registrar-producto',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './registrar-producto.component.html',
  styleUrl: './registrar-producto.component.css'
})
export class RegistrarProductoComponent {

  nuevoProducto: Producto = {
    idProducto: 0,
    nombreProducto: "",
    precioProducto: 0,
    marcaProducto: ""
  };

  constructor(private productoService: ProductoService, private router: Router) {}

  registrarProducto(): void {
    this.productoService.registrarProducto(this.nuevoProducto).subscribe({
      next: response => {
        console.log('Producto registrado con éxito:', response);
        alert('✅ Producto registrado correctamente');
        this.router.navigate(['/listadoProductos']);
      },
      error: err => {
        console.error('Error al registrar el producto:', err);
        alert('❌ Error al registrar el producto');
      }
    });
  }

  volverListado(): void {
    this.router.navigate(['/listadoProductos']);
  }
}
