import { Component, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { FoodService, Product } from '../../services/food';

@Component({
  selector: 'app-admin-dashboard',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './admin-dashboard.html',
  styleUrls: ['./admin-dashboard.css'],
})
export class AdminDashboardComponent {
  searchQuery = '';
  searchResults: Product[] = [];

  private foodService = inject(FoodService);
  approvedProducts = this.foodService.approvedProducts;

  search() {
    if (!this.searchQuery.trim()) return;
    this.foodService.searchOps(this.searchQuery).subscribe((res) => {
      this.searchResults = res;
    });
  }

  addToApproved(product: Product) {
    this.foodService.approveProduct(product);
  }

  removeFromApproved(id: string) {
    if (confirm('Remove ' + id + '?')) {
      this.foodService.removeProduct(id);
    }
  }
}
