package com.nexacorp.ai.insights.validation;

import net.sf.jsqlparser.JSQLParserException;
import net.sf.jsqlparser.expression.ExpressionVisitorAdapter;
import net.sf.jsqlparser.parser.CCJSqlParserUtil;
import net.sf.jsqlparser.schema.Column;
import net.sf.jsqlparser.statement.Statement;
import net.sf.jsqlparser.statement.select.PlainSelect;
import net.sf.jsqlparser.statement.select.Select;
import net.sf.jsqlparser.statement.select.SelectItem;
import net.sf.jsqlparser.statement.select.SelectItemVisitorAdapter;
import net.sf.jsqlparser.util.TablesNamesFinder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class SqlParsingService {

    public ParsedSql parse(String sql) {

        try {
            Statement statement = CCJSqlParserUtil.parse(sql);

            String statementType = statement.getClass().getSimpleName().toUpperCase();

            Set<String> tables = extractTables(statement);
            Set<String> columns = extractColumns(statement);

            boolean hasLimit = false;
            if (statement instanceof Select select) {
                if (select.getSelectBody() instanceof PlainSelect plainSelect) {
                    hasLimit = plainSelect.getLimit() != null;
                }
            }

            return new ParsedSql(statementType, tables, columns, hasLimit);

        } catch (JSQLParserException e) {
            throw new IllegalArgumentException("Invalid SQL: " + sql, e);
        }
    }

    private Set<String> extractColumns(Statement statement) {
        Set<String> columns = new HashSet<>();

        if (statement instanceof Select select) {
            if (select.getSelectBody() instanceof PlainSelect plainSelect) {
                for (SelectItem item : plainSelect.getSelectItems()) {
                    item.accept(new SelectItemVisitorAdapter() {
                        @Override
                        public void visit(SelectItem expressionItem) {
                            expressionItem.getExpression().accept(new ExpressionVisitorAdapter() {
                                @Override
                                public void visit(Column column) {
                                    columns.add(column.getColumnName());
                                }
                            });
                        }
                    });
                }
            }
        }
        return columns;
    }

    private Set<String> extractTables(Statement statement) {
        TablesNamesFinder finder = new TablesNamesFinder();
        List<String> tableList = finder.getTableList(statement);
        return new HashSet<>(tableList);
    }
}
