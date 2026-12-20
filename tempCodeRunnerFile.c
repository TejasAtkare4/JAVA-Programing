int main(){
    char grade;
    scanf("%c",&grade);
    switch (grade)
    {
     case 'A' : printf("Excllent");
    break;
    case 'B' : printf("Good");
    break;
    case 'C' : printf("pass");
    break;
    case 'D' : printf("fail");
    break;
    default :("invalid grade");
    }


   return 0;
}