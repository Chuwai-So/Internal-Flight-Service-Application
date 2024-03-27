package businesslogic;

class EmployeeNoTFoundException  extends Exception
{
    public EmployeeNoTFoundException (String str)
    {
        // calling the constructor of parent Exception
        super(str);
    }
}


