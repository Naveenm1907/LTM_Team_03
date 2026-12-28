import { Component } from '@angular/core';
import { AccountTS } from '../../types/tstypes/Accountts';

@Component({
  selector: 'app-accountsample',
  templateUrl: './accountsample.component.html'
})
export class AccountsampleComponent {

  account: AccountTS;

  constructor() {
    this.account = new AccountTS(
      '101',
      5000,
      '1'
    );
  }
}