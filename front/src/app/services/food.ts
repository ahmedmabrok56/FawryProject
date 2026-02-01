import { Injectable, signal } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { map } from 'rxjs/operators';
import { Observable } from 'rxjs';

export interface Product {
  id: string;
  name: string;
  category: string;
  image: string;
  calories: number;
  price: number;
  brand: string;
  instructions?: string; // For details
}

@Injectable({
  providedIn: 'root',
})
export class FoodService {
  private apiUrl = 'https://www.themealdb.com/api/json/v1/1/search.php?s=';

  approvedProducts = signal<Product[]>(this.loadApproved());

  constructor(private http: HttpClient) {}

  searchOps(query: string): Observable<Product[]> {
    return this.http.get<any>(this.apiUrl + query).pipe(
      map((res) => {
        if (!res.meals) return [];
        return res.meals.map((m: any) => ({
          id: m.idMeal,
          name: m.strMeal,
          category: m.strCategory,
          image: m.strMealThumb,
          instructions: m.strInstructions,
          calories: Math.floor(Math.random() * 500) + 50,
          price: parseFloat((Math.random() * 20 + 5).toFixed(2)),
          brand: 'Tasty Brand ' + Math.floor(Math.random() * 100),
        }));
      }),
    );
  }

  approveProduct(product: Product) {
    const current = this.approvedProducts();
    // Check dupe
    if (!current.find((p) => p.id === product.id)) {
      const updated = [...current, product];
      this.approvedProducts.set(updated);
      this.saveApproved(updated);
    }
  }

  removeProduct(id: string) {
    const updated = this.approvedProducts().filter((p) => p.id !== id);
    this.approvedProducts.set(updated);
    this.saveApproved(updated);
  }

  private loadApproved(): Product[] {
    const data = localStorage.getItem('approvedProducts');
    return data ? JSON.parse(data) : [];
  }

  private saveApproved(products: Product[]) {
    localStorage.setItem('approvedProducts', JSON.stringify(products));
  }
}
