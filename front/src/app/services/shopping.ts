import { Injectable, signal } from '@angular/core';
import { Product } from './food';

@Injectable({
  providedIn: 'root',
})
export class ShoppingService {
  shoppingList = signal<Product[]>(this.loadShoppingList());

  addToCart(product: Product) {
    const current = this.shoppingList();
    if (!current.find((p) => p.id === product.id)) {
      const updated = [...current, product];
      this.shoppingList.set(updated);
      this.saveShoppingList(updated);
    }
  }

  removeFromCart(productId: string) {
    const updated = this.shoppingList().filter((p) => p.id !== productId);
    this.shoppingList.set(updated);
    this.saveShoppingList(updated);
  }

  isInCart(productId: string): boolean {
    return !!this.shoppingList().find((p) => p.id === productId);
  }

  private loadShoppingList(): Product[] {
    const data = localStorage.getItem('shoppingList');
    return data ? JSON.parse(data) : [];
  }

  private saveShoppingList(products: Product[]) {
    localStorage.setItem('shoppingList', JSON.stringify(products));
  }
}
