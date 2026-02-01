import { Component, signal, inject, computed } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { FoodService, Product } from '../../services/food';
import { ShoppingService } from '../../services/shopping';

@Component({
  selector: 'app-user-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './user-dashboard.html',
  styleUrls: ['./user-dashboard.css'],
})
export class UserDashboardComponent {
  private foodService = inject(FoodService);
  private shoppingService = inject(ShoppingService);

  allProducts = this.foodService.approvedProducts;
  shoppingList = this.shoppingService.shoppingList;

  searchTerm = signal('');
  selectedCategory = signal('');

  categories = computed(() => {
    const cats = this.allProducts().map((p) => p.category);
    return [...new Set(cats)];
  });

  filteredProducts = computed(() => {
    const term = this.searchTerm().toLowerCase();
    const cat = this.selectedCategory();

    return this.allProducts().filter((p) => {
      const matchesSearch =
        p.name.toLowerCase().includes(term) || p.brand.toLowerCase().includes(term);
      const matchesCategory = !cat || p.category === cat;
      return matchesSearch && matchesCategory;
    });
  });

  selectedProduct = signal<Product | null>(null);

  viewDetails(product: Product) {
    this.selectedProduct.set(product);
  }

  closeDetails() {
    this.selectedProduct.set(null);
  }

  addToShoppingList(product: Product) {
    this.shoppingService.addToCart(product);
  }

  removeFromShoppingList(productId: string) {
    this.shoppingService.removeFromCart(productId);
  }

  isProductInList(productId: string) {
    return this.shoppingService.isInCart(productId);
  }
}
