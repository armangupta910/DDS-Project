package com.iitj.adb.emp.db.parser.globaldefinition;

/**
 * Used for JoinExpression in where and having
 *  
 *
 */
public class JoinExpression{
	public String leftTableName;
	public String rightTableName;
	public String leftColumn;
	public String rigthColumn;
	public String op;
}