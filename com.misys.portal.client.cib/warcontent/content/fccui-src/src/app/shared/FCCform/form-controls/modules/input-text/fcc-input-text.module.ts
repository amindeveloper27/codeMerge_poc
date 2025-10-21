import { NgModule } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FCCInputTextComponent } from './fcc-input-text.component';
import { OverlayPanelModule } from 'primeng/overlaypanel';
import { MatLegacyInputModule as MatInputModule } from '@angular/material/legacy-input';
import { MatLegacyFormFieldModule as MatFormFieldModule } from '@angular/material/legacy-form-field';
import { ReactiveFormsModule } from '@angular/forms';
import { TranslateModule } from '@ngx-translate/core';
import { TooltipInfoModule } from '../../../../../common/directives/tooltip-info/tooltip-info.module';

@NgModule({
    declarations: [InputTextModule.rootComponent],
    imports: [
        CommonModule,
        TranslateModule,
        ReactiveFormsModule,
        OverlayPanelModule,
        MatInputModule,
        MatFormFieldModule,
        TooltipInfoModule
    ],
    exports: [InputTextModule.rootComponent]
})
export class InputTextModule {
  static rootComponent = FCCInputTextComponent;
}
