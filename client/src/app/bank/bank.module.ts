import { NgModule } from "@angular/core";
import { CommonModule } from "@angular/common";

import { BankRoutingModule } from "./bank-routing.module";
import { ReactiveFormsModule } from "@angular/forms";

import { HttpClientModule } from "@angular/common/http";
import { AccountsampleComponent } from './components/accountsample/accountsample.component';

import { CustomersampleComponent } from './components/customersample/customersample.component';

@NgModule({
  declarations: [],
  imports: [
    CommonModule,
    BankRoutingModule,
    ReactiveFormsModule,
    HttpClientModule,
    AccountsampleComponent,
    CustomersampleComponent
  ],
  exports: [
    
  ]
})
export class BankModule {}
