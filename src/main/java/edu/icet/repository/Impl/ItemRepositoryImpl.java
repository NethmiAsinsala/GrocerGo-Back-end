package edu.icet.repository.Impl;

import edu.icet.model.Item;
import edu.icet.repository.ItemRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
@RequiredArgsConstructor
public class ItemRepositoryImpl implements ItemRepository {

    final private JdbcTemplate jdbcTemplate;

    @Override
    public boolean addItem(Item item) {
        String sql = "INSERT INTO item VALUE(?,?,?,?,?)";
        return jdbcTemplate.update(sql,
                item.getCode(),
                item.getDescription(),
                item.getPackSize(),
                item.getUnitPrice(),
                item.getQtyOnHand()
        )>0;
    }

    @Override
    public boolean updateItem(Item item) {
        return false;
    }

    @Override
    public boolean deleteItem(String code) {
        return false;
    }

    @Override
    public List<Item> getAll() {
        String sql = "SELECT * FROM item";

        return jdbcTemplate.query(sql, (rs, rowNum) ->
                new Item(
                        rs.getString(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getDouble(4),
                        rs.getInt(5)
                )
        );
    }
}
