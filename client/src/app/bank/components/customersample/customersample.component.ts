import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CustomerTS } from '../../types/tstypes/Customerts';

@Component({
  selector: 'app-customersample',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './customersample.component.html',
  styleUrls: ['./customersample.component.css']
})
export class CustomersampleComponent {

  customer: CustomerTS;

  message: string = '';

  constructor() {
    this.customer = new CustomerTS(
      'jhon',
      'jhon@gmail.com',
      'jhonuser',
      'User',
      'User',
      '1'
    );
  }

  showEmail(): void {
    this.message = `Customer Email: ${this.customer.email}`;
  }

  changeRole(): void {
    this.customer.role = 'Admin';
    this.message = 'Customer role changed to Admin';
  }

  clearCustomer(): void {
    this.customer = new CustomerTS(
      '',
      '',
      '',
      '',
      '',
      ''
    );

    this.message = 'Customer details cleared';
  }
}