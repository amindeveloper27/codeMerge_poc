import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { InputDropdownFilterComponent } from './input-dropdown-filter.component';
import { OverlayPanelModule } from 'primeng/overlaypanel';
import { DropdownModule } from 'primeng/dropdown';
import { ReactiveFormsModule } from '@angular/forms';
import { TranslateModule } from '@ngx-translate/core';
import { TooltipInfoModule } from '../../../../../common/directives/tooltip-info/tooltip-info.module';

@NgModule({
    declarations: [InputDropdownFilterModule.rootComponent],
    imports: [
        CommonModule,
        TranslateModule,
        ReactiveFormsModule,
        OverlayPanelModule,
        DropdownModule,
        TooltipInfoModule
    ],
    exports: [InputDropdownFilterModule.rootComponent]
})
export class InputDropdownFilterModule {
  static rootComponent = InputDropdownFilterComponent;
}
