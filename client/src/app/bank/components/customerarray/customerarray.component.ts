import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { CustomerTS } from '../../types/tstypes/Customerts';

@Component({
  selector: 'app-customerarray',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './customerarray.component.html',
  styleUrls: ['./customerarray.component.css']
})
export class CustomerarrayComponent {

  customers: CustomerTS[] = [
    new CustomerTS(
      'John Doe',
      'john@example.com',
      'john_Doe',
      'Password123',
      'USER',
      '1'
    ),

    new CustomerTS(
      'Alice Smith',
      'alice@example.com',
      'alice_smith',
      'Password456',
      'ADMIN',
      '2'
    )
  ];

  compactCustomerJson(customer: CustomerTS): string {
  return JSON.stringify(customer);
}
}