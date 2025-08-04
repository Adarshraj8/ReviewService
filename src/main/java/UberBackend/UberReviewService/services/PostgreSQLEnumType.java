package UberBackend.UberReviewService.services;



import org.hibernate.type.EnumType;
import java.sql.Types;

public class PostgreSQLEnumType<T extends Enum<T>> extends EnumType<T> {
    @Override
    public int getSqlType() {
        return Types.OTHER; // Ensures PostgreSQL ENUM is handled correctly
    }
}



