package persistence;

import datarecords.Extra;
import datarecords.ExtraType;

import java.util.List;

public interface ExtraService {
    public List<Extra> getExtraByTicketId(int id);

    public ExtraType getExtraType();
}
