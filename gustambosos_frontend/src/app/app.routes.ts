import { Routes } from '@angular/router';
import { Collection } from './../features/catalog/pages/collection/collection';

export const routes: Routes = [
    { path: '', component: Collection },
    { path: '**', redirectTo: '' },
];
