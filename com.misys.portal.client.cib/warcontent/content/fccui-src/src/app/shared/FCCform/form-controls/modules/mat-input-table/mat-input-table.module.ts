import { CUSTOM_ELEMENTS_SCHEMA, NgModule, Injectable } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatTableModule } from '@angular/material/table';
import { MatPaginatorModule, MatPaginatorIntl } from '@angular/material/paginator';
import { MatInputTableComponent } from './mat-input-table.component';
import { TranslateModule } from '@ngx-translate/core';
import { ReactiveFormsModule } from '@angular/forms';

@Injectable()
export class CustomMatPaginatorIntl extends MatPaginatorIntl {
  getRangeLabel = (page: number, pageSize: number, length: number): string => {
    if (length === 0) {
      return `0 of ${length}`;
    }
    const dir = localStorage.getItem('langDir');
    const startIndex = page * pageSize;
    const endIndex = startIndex < length ? Math.min(startIndex + pageSize, length) : startIndex + pageSize;
    if (dir === 'rtl') {
      return `${length} of ${endIndex} - ${startIndex + 1}`;
    } else {
      return `${startIndex + 1} - ${endIndex} of ${length}`;
    }
  };
}

@NgModule({
  declarations: [MatInputTableModule.rootComponent],
  imports: [
    CommonModule,
    TranslateModule,
    ReactiveFormsModule,
    MatTableModule, MatPaginatorModule
  ],
  exports: [MatInputTableModule.rootComponent],
  providers: [
    { provide: MatPaginatorIntl, useClass: CustomMatPaginatorIntl }
  ],
  schemas: [CUSTOM_ELEMENTS_SCHEMA]
})
export class MatInputTableModule { 
  static rootComponent = MatInputTableComponent;
}
