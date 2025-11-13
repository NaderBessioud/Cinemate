import {Salle} from './salle';
import {Film} from './Film';

export class Presentation {
  id:any;
  date:any;
  heure:any;
  sallepres:Salle=new Salle();
  filmpres:Film=new Film();
}
