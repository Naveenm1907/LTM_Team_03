import { Component } from '@angular/core';
import { FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Customer } from '../../types/Customer';
import { of } from 'rxjs';
import { CustomerTS } from '../../types/tstypes/Customerts';

@Component({
  selector: 'app-customersample',
  templateUrl: './customersample.component.html'
})
export class CustomersampleComponent {

  customer: CustomerTS;

  constructor() {
    this.customer = new CustomerTS(
      'John Doe',
      'john@example.com',
      'john_doe',
      'Password123',
      'USER',
      '1'
    );
  }
}

