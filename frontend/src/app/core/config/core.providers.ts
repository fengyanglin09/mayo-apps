import {Provider} from "@angular/core";
import {ENVIRONMENT} from './environment.token';
import {environment} from '../../../environments/environment';



export const CORE_PROVIDERS: Provider[] = [
    {provide: ENVIRONMENT, useValue: environment}
];
