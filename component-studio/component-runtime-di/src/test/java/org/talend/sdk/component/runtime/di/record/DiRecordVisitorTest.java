/**
 * Copyright (C) 2006-2026 Talend Inc. - www.talend.com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package org.talend.sdk.component.runtime.di.record;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.talend.sdk.component.api.record.SchemaProperty.ORIGIN_TYPE;
import static org.talend.sdk.component.api.record.SchemaProperty.STUDIO_TYPE;

import java.io.File;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.math.BigDecimal;
import java.nio.ByteBuffer;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;

import org.dom4j.DocumentException;
import org.dom4j.io.SAXReader;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.talend.sdk.component.api.record.Record;
import org.talend.sdk.component.api.record.Schema;
import org.talend.sdk.component.api.record.Schema.Type;
import org.talend.sdk.component.api.record.SchemaProperty;
import org.talend.sdk.component.runtime.di.schema.StudioTypes;
import org.talend.sdk.component.runtime.record.RecordImpl;

import routines.system.Document;
import routines.system.Dynamic;

import lombok.Getter;
import lombok.ToString;

class DiRecordVisitorTest extends VisitorsTest {

    @Test
    void visit() {
        SAXReader reader = new SAXReader();
        try {
            DOCUMENT.setDocument(reader.read(new File("src/test/resources/documentTest.xml")));
        } catch (DocumentException e) {
            Assertions.fail("can not read the document file");
        }

        final Record record = factory
                .newRecordBuilder()
                .withString("id", ":testing:")
                .withString("name", NAME)
                .withInt(factory.newEntryBuilder()
                        .withName("shortP")
                        .withType(Type.INT)
                        .withProp(STUDIO_TYPE, StudioTypes.SHORT)
                        .build(), SHORT)
                .withInt(factory.newEntryBuilder()
                        .withName("shortC")
                        .withType(Type.INT)
                        .withProp(STUDIO_TYPE, StudioTypes.SHORT)
                        .build(), SHORT)
                .withInt("intP", INT)
                .withInt("intC", INT)
                .withLong("longP", LONG)
                .withLong("longC", LONG)
                .withFloat("floatP", FLOAT)
                .withFloat("floatC", FLOAT)
                .withDouble("doubleP", DOUBLE)
                .withDouble("doubleC", DOUBLE)
                .withBytes("bytes0", BYTES0)
                .withString("bytes1", new String(BYTES1))
                .withDateTime("date0", DATE)
                .withString("date1", ZONED_DATE_TIME.toString())
                .withDateTime("date2", ZONED_DATE_TIME)
                .withLong("date3", ZONED_DATE_TIME.toInstant().toEpochMilli())
                .withInstant(factory.newEntryBuilder()
                        .withName("date4")
                        .withType(Type.DATETIME)
                        .withProp(STUDIO_TYPE, StudioTypes.DATE)
                        .build(), INSTANT)
                .withString(factory.newEntryBuilder()
                        .withName("bigDecimal0")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.BIGDECIMAL)
                        .build(), BIGDEC.toString())
                .withDecimal(factory.newEntryBuilder()
                        .withName("bigDecimal1")
                        .withType(Type.DECIMAL)
                        .build(), BIGDEC)
                .withBoolean("bool1", true)
                .withString("dynString", "stringy")
                .withInt("dynInteger", INT)
                .withDouble("dynDouble", DOUBLE)
                .withBytes("dynBytes", BYTES0)
                .withBytes("dynBytesArray", BYTES0)
                .withBytes("dynBytesBuffer", ByteBuffer.allocate(100).wrap(BYTES0).array())
                .withBytes("dynBytesWString", String.valueOf(BYTES0).getBytes())
                .withString(factory.newEntryBuilder()
                        .withName("dynBigDecimal")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.BIGDECIMAL)
                        .withProp(ORIGIN_TYPE, "DECIMAL")
                        .build(), BIGDEC.toString())
                .withDecimal(factory.newEntryBuilder()
                        .withName("dynBigDecimal2")
                        .withType(Type.DECIMAL)
                        .build(), BIGDEC)
                .withInt(factory.newEntryBuilder()
                        .withName("dynShort")
                        .withType(Type.INT)
                        .withProp(STUDIO_TYPE, StudioTypes.SHORT)
                        .build(), SHORT)
                .withString(factory.newEntryBuilder()
                        .withName("dynChar")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.CHARACTER)
                        .build(), String.valueOf(Character.MAX_VALUE))
                .withString(factory.newEntryBuilder()
                        .withName("dynDocument")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.DOCUMENT)
                        .build(), DOCUMENT.toString())
                .with(factory.newEntryBuilder()
                        .withName("dynObject")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.OBJECT)
                        .build(), OBJECT)
                .with(factory.newEntryBuilder()
                        .withName("document")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.DOCUMENT)
                        .build(), DOCUMENT)
                .withString(factory.newEntryBuilder()
                        .withName("documentFromString")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.DOCUMENT)
                        .build(), DOCUMENT.toString())
                .withRecord("object0", RECORD)
                .with(factory.newEntryBuilder()
                        .withName("object1")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.OBJECT)
                        .build(), OBJECT)
                .withRecord("RECORD", RECORD)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("array0")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.INT).build())
                        .build(), INTEGERS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("STRINGS")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.STRING).build())
                        .build(), STRINGS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("LONGS")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.LONG).build())
                        .build(), LONGS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("FLOATS")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.FLOAT).build())
                        .build(), FLOATS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("DOUBLES")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.DOUBLE).build())
                        .build(), DOUBLES)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("BOOLEANS")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.BOOLEAN).build())
                        .build(), BOOLEANS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("BYTES")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.BYTES).build())
                        .build(), BYTES)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("DATES")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.DATETIME).build())
                        .build(), DATES)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("RECORDS")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.RECORD).build())
                        .build(), RECORDS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("BIG_DECIMALS")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.STRING).build())
                        .build(), BIG_DECIMALS)
                .withArray(factory
                        .newEntryBuilder()
                        .withName("BIG_DECIMALS2")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.DECIMAL).build())
                        .build(), BIG_DECIMALS)
                //
                .build();
        //
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct.class, Collections.emptyMap());
        final RowStruct rowStruct = (RowStruct) visitor.visit(record);
        assertNotNull(rowStruct);
        // asserts rowStruct::members
        assertEquals(":testing:", rowStruct.id);
        assertEquals(NAME, rowStruct.name);
        assertEquals(SHORT, rowStruct.shortP);
        assertEquals(SHORT, rowStruct.shortC);
        assertEquals(INT, rowStruct.intP);
        assertEquals(INT, rowStruct.intC);
        assertEquals(LONG, rowStruct.longP);
        assertEquals(LONG, rowStruct.longC);
        assertEquals(FLOAT, rowStruct.floatP);
        assertEquals(FLOAT, rowStruct.floatC);
        assertEquals(DOUBLE, rowStruct.doubleP);
        assertEquals(DOUBLE, rowStruct.doubleC);
        assertEquals(DATE.toInstant(), rowStruct.date0.toInstant());
        assertEquals(ZONED_DATE_TIME.toInstant(), rowStruct.date1.toInstant());
        assertEquals(ZONED_DATE_TIME.toInstant(), rowStruct.date2.toInstant());
        assertEquals(ZONED_DATE_TIME.toInstant(), rowStruct.date3.toInstant());
        assertEquals(Timestamp.from(INSTANT), rowStruct.date4);
        assertEquals(BIGDEC.doubleValue(), rowStruct.bigDecimal0.doubleValue());

        assertEquals(BIGDEC, rowStruct.bigDecimal0);
        assertEquals(BIGDEC, rowStruct.bigDecimal1);

        assertFalse(rowStruct.bool0);
        assertTrue(rowStruct.bool1);
        assertArrayEquals(BYTES0, rowStruct.bytes0);
        assertArrayEquals(BYTES1, rowStruct.bytes1);
        assertEquals(RECORD, rowStruct.object0);
        assertEquals(OBJECT, rowStruct.object1);

        // asserts rowStruct::document
        assertNotNull(rowStruct.document);
        assertTrue(rowStruct.document instanceof Document);
        assertEquals(DOCUMENT.toString(), rowStruct.document.toString());
        assertNotNull(rowStruct.documentFromString);
        assertEquals(DOCUMENT.toString(), rowStruct.documentFromString.toString());

        // asserts rowStruct::dynamic
        assertNotNull(rowStruct.dynamic);
        assertNotNull(rowStruct.dynamic.metadatas);
        Object dynObject = rowStruct.dynamic.getColumnValue("dynBytes");
        assertTrue(dynObject instanceof byte[]);
        assertEquals(BYTES0, dynObject);
        assertArrayEquals(BYTES0, (byte[]) dynObject);
        dynObject = rowStruct.dynamic.getColumnValue("dynBytesArray");
        assertTrue(dynObject instanceof byte[]);
        assertEquals(BYTES0, dynObject);
        assertArrayEquals(BYTES0, (byte[]) dynObject);
        dynObject = rowStruct.dynamic.getColumnValue("dynBytesBuffer");
        assertTrue(dynObject instanceof byte[]);
        assertEquals(BYTES0, dynObject);
        assertArrayEquals(BYTES0, (byte[]) dynObject);
        dynObject = rowStruct.dynamic.getColumnValue("dynBytesWString");
        assertTrue(dynObject instanceof byte[]);
        assertArrayEquals(String.valueOf(BYTES0).getBytes(), (byte[]) dynObject);

        String originType = rowStruct.dynamic.getColumnMetadata(7).getDbType();
        assertEquals("DECIMAL", originType);
        dynObject = rowStruct.dynamic.getColumnValue("dynBigDecimal");
        assertTrue(dynObject instanceof BigDecimal);
        assertEquals(BIGDEC, dynObject);
        dynObject = rowStruct.dynamic.getColumnValue("dynBigDecimal2");
        assertTrue(dynObject instanceof BigDecimal);
        assertEquals(BIGDEC, dynObject);
        dynObject = rowStruct.dynamic.getColumnValue("dynDocument");
        assertTrue(dynObject instanceof String);
        assertEquals(DOCUMENT.toString(), dynObject);

        dynObject = rowStruct.dynamic.getColumnValue("dynShort");
        assertTrue(dynObject instanceof Short);
        assertEquals(SHORT, dynObject);
        dynObject = rowStruct.dynamic.getColumnValue("dynChar");
        assertTrue(dynObject instanceof Character);
        assertEquals(Character.MAX_VALUE, dynObject);

        dynObject = rowStruct.dynamic.getColumnValue("dynObject");
        assertTrue(dynObject instanceof Object);
        assertEquals(OBJECT, dynObject);

        //
        assertEquals(INTEGERS, rowStruct.array0);
        assertEquals(RECORD, rowStruct.dynamic.getColumnValue("RECORD"));
        assertEquals("one", ((Record) rowStruct.dynamic.getColumnValue("RECORD")).getString("str"));
        assertEquals(1, ((Record) rowStruct.dynamic.getColumnValue("RECORD")).getInt("ntgr"));
        assertEquals(STRINGS, rowStruct.dynamic.getColumnValue("STRINGS"));
        assertEquals(LONGS, rowStruct.dynamic.getColumnValue("LONGS"));
        assertEquals(FLOATS, rowStruct.dynamic.getColumnValue("FLOATS"));
        assertEquals(DOUBLES, rowStruct.dynamic.getColumnValue("DOUBLES"));
        assertEquals(BOOLEANS, rowStruct.dynamic.getColumnValue("BOOLEANS"));
        assertEquals(BYTES, rowStruct.dynamic.getColumnValue("BYTES"));
        assertEquals(DATES, rowStruct.dynamic.getColumnValue("DATES"));
        assertEquals(RECORDS, rowStruct.dynamic.getColumnValue("RECORDS"));
        final List<Record> records = (List<Record>) rowStruct.dynamic.getColumnValue("RECORDS");
        records.forEach(r -> {
            assertEquals(1, r.getInt("ntgr"));
            assertEquals("one", r.getString("str"));
        });
        assertEquals(BIG_DECIMALS, rowStruct.dynamic.getColumnValue("BIG_DECIMALS"));
        assertEquals(BIG_DECIMALS, rowStruct.dynamic.getColumnValue("BIG_DECIMALS2"));
    }

    @Test
    void visitWithMeta() {
        // preparation
        final Schema.Entry field1 =
                VisitorsTest.factory.newEntryBuilder().withName("field1").withType(Type.STRING).build();
        final Schema.Entry meta1 = VisitorsTest.factory
                .newEntryBuilder()
                .withName("meta1")
                .withType(Type.STRING)
                .withMetadata(true)
                .build();

        final Schema.Entry subField1 =
                VisitorsTest.factory.newEntryBuilder().withName("subField").withType(Type.STRING).build();
        final Schema subRecord = VisitorsTest.factory.newSchemaBuilder(Type.RECORD).withEntry(subField1).build();

        final Schema.Entry sub1 = VisitorsTest.factory.newEntryBuilder().withName("s1").withType(Type.STRING).build();
        final Schema.Entry sub2 = VisitorsTest.factory
                .newEntryBuilder()
                .withName("s2") //
                .withType(Type.RECORD) //
                .withElementSchema(subRecord)
                .build();

        final Schema subRecord2 = VisitorsTest.factory
                .newSchemaBuilder(Type.RECORD) //
                .withEntry(sub1) //
                .withEntry(sub2) //
                .build();

        final Schema.Entry subRecordEntry = VisitorsTest.factory
                .newEntryBuilder()
                .withName("sub") //
                .withType(Type.RECORD) //
                .withMetadata(true) //
                .withElementSchema(subRecord2) //
                .build();

        final Schema schema = VisitorsTest.factory
                .newSchemaBuilder(Type.RECORD) //
                .withEntry(field1) //
                .withEntry(meta1) //
                .withEntry(subRecordEntry)
                .build();

        final Record internalRecord =
                VisitorsTest.factory.newRecordBuilder(subRecord).withString("subField", "subFieldValue").build();

        final Record sub = VisitorsTest.factory
                .newRecordBuilder(subRecord2)
                .withString("s1", "values1")
                .withRecord(sub2, internalRecord)
                .build();

        final Record record = VisitorsTest.factory
                .newRecordBuilder(schema) //
                .withString("field1", "value1") //
                .withString("meta1", "valueMeta") //
                .withRecord(subRecordEntry, sub)
                .build();
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct2.class, Collections.emptyMap());

        // call tested method
        final Object visit = visitor.visit(record);

        // Check
        Assertions.assertTrue(visit instanceof RowStruct2);
        RowStruct2 row = (RowStruct2) visit;
        Assertions.assertEquals("value1", row.field1);
        Assertions.assertEquals("valueMeta", row.meta1);
    }

    @Test
    void testSpecialNameForDynamic() {
        final Schema.Entry entry = factory.newEntryBuilder().withName("the$name").withType(Type.STRING).build();
        final Schema schemaAllSpecialName = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(entry)
                .withProp(SchemaProperty.ALLOW_SPECIAL_NAME, "true")
                .build();
        final Record record1 = factory
                .newRecordBuilder(schemaAllSpecialName)
                .with(entry, "")
                .build();
        final DiRecordVisitor visitor1 = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final RowStruct3 rowStruct1 = (RowStruct3) visitor1.visit(record1);
        assertNotNull(rowStruct1);
        assertEquals("the$name", rowStruct1.dyn.getColumnMetadata(0).getName());
        assertEquals("the$name", rowStruct1.dyn.getColumnMetadata(0).getDbName());

        final Schema schemaNotAllSpecialName = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(entry)
                .build();
        final Record record2 = factory
                .newRecordBuilder(schemaNotAllSpecialName)
                .with(entry, "")
                .build();
        final DiRecordVisitor visitor2 = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final RowStruct3 rowStruct2 = (RowStruct3) visitor2.visit(record2);
        assertNotNull(rowStruct2);
        assertEquals("the_name", rowStruct2.dyn.getColumnMetadata(0).getName());
        assertEquals("the$name", rowStruct2.dyn.getColumnMetadata(0).getDbName());
    }

    @Test
    void testDynamicColumnsStableAfterMetadataRename() {
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final Schema schema = newStringSchema(Arrays.asList("Id", "FirstName", "LAST_NAME"));

        final RowStruct3 row1 = (RowStruct3) visitor.visit(newStringRecord(schema, "a"));
        assertEquals(3, row1.dyn.getColumnCount());
        // simulate Studio components (ex: tPostgresqlOutput) lowercasing the shared metadata
        row1.dyn.metadatas.forEach(m -> m.setName(m.getName().toLowerCase()));

        final RowStruct3 row2 = (RowStruct3) visitor.visit(newStringRecord(schema, "b"));
        assertEquals(3, row2.dyn.getColumnCount());
        assertEquals("b_Id", row2.dyn.getColumnValue(0));
        assertEquals("b_FirstName", row2.dyn.getColumnValue(1));
        assertEquals("b_LAST_NAME", row2.dyn.getColumnValue(2));
    }

    @Test
    void testWideDynamicColumnsStableAfterMetadataRename() {
        final List<String> names = new ArrayList<>();
        for (int i = 0; i < 400; i++) {
            names.add("Col" + i);
        }
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final Schema schema = newStringSchema(names);

        final RowStruct3 row1 = (RowStruct3) visitor.visit(newStringRecord(schema, "a"));
        row1.dyn.metadatas.forEach(m -> m.setName(m.getName().toLowerCase()));
        final RowStruct3 row2 = (RowStruct3) visitor.visit(newStringRecord(schema, "b"));

        assertEquals(400, row2.dyn.getColumnCount());
        assertEquals("b_Col0", row2.dyn.getColumnValue(0));
        assertEquals("b_Col399", row2.dyn.getColumnValue(399));
    }

    @Test
    void testNewDynamicColumnAddedOnceAfterMetadataRename() {
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final Schema schema = newStringSchema(Arrays.asList("Id", "Name"));
        final Schema extraSchema = newStringSchema(Arrays.asList("Id", "Name", "Extra"));

        final RowStruct3 row1 = (RowStruct3) visitor.visit(newStringRecord(schema, "a"));
        row1.dyn.metadatas.forEach(m -> m.setName(m.getName().toLowerCase()));
        final RowStruct3 row2 = (RowStruct3) visitor.visit(newStringRecord(extraSchema, "b"));
        assertEquals(3, row2.dyn.getColumnCount());
        row2.dyn.metadatas.forEach(m -> m.setName(m.getName().toLowerCase()));
        final RowStruct3 row3 = (RowStruct3) visitor.visit(newStringRecord(extraSchema, "c"));

        assertEquals(3, row3.dyn.getColumnCount());
        assertEquals("c_Id", row3.dyn.getColumnValue(0));
        assertEquals("c_Name", row3.dyn.getColumnValue(1));
        assertEquals("c_Extra", row3.dyn.getColumnValue(2));
    }

    @Test
    void testNewDynamicColumnDoesNotOverwriteRenamedColumn() {
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final Schema schema = newStringSchema(Arrays.asList("Foo"));
        final Schema extraSchema = newStringSchema(Arrays.asList("Foo", "foo"));

        final RowStruct3 row1 = (RowStruct3) visitor.visit(newStringRecord(schema, "a"));
        row1.dyn.metadatas.forEach(m -> m.setName(m.getName().toLowerCase()));
        final RowStruct3 row2 = (RowStruct3) visitor.visit(newStringRecord(extraSchema, "b"));

        assertEquals(2, row2.dyn.getColumnCount());
        assertEquals("b_Foo", row2.dyn.getColumnValue(0));
        assertEquals("b_foo", row2.dyn.getColumnValue(1));
    }

    @Test
    void testSpecialNameDynamicColumnsStableAfterMetadataRename() {
        final Schema.Entry entry1 = factory.newEntryBuilder()
                .withName("the_name")
                .withRawName("the$name")
                .withType(Type.STRING)
                .build();
        final Schema.Entry entry2 = factory.newEntryBuilder().withName("other").withType(Type.STRING).build();
        final Schema schema = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(entry1)
                .withEntry(entry2)
                .withProp(SchemaProperty.ALLOW_SPECIAL_NAME, "true")
                .build();
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());

        final RowStruct3 row1 = (RowStruct3) visitor
                .visit(factory.newRecordBuilder(schema).with(entry1, "a1").with(entry2, "a2").build());
        row1.dyn.metadatas.forEach(m -> m.setName(m.getName().toUpperCase()));
        final RowStruct3 row2 = (RowStruct3) visitor
                .visit(factory.newRecordBuilder(schema).with(entry1, "b1").with(entry2, "b2").build());

        assertEquals(2, row2.dyn.getColumnCount());
        assertEquals("b1", row2.dyn.getColumnValue(0));
        assertEquals("b2", row2.dyn.getColumnValue(1));
    }

    @Test
    void testNestedRecordDynamicColumnsStableAfterMetadataRename() {
        final Schema childSchema = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(factory.newEntryBuilder().withName("Child").withType(Type.STRING).build())
                .build();
        final Schema.Entry parentEntry = factory.newEntryBuilder()
                .withName("Parent")
                .withType(Type.RECORD)
                .withElementSchema(childSchema)
                .build();
        final Schema schema = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(factory.newEntryBuilder().withName("Id").withType(Type.STRING).build())
                .withEntry(parentEntry)
                .build();
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());

        final RowStruct3 row1 = (RowStruct3) visitor.visit(newNestedRecord(schema, parentEntry, childSchema, "a"));
        final int columnCount = row1.dyn.getColumnCount();
        assertEquals("a_Id", row1.dyn.getColumnValue(0));
        row1.dyn.metadatas.forEach(m -> m.setName(m.getName().toLowerCase()));

        final RowStruct3 row2 = (RowStruct3) visitor.visit(newNestedRecord(schema, parentEntry, childSchema, "b"));
        assertEquals(columnCount, row2.dyn.getColumnCount());
        assertEquals("b_Id", row2.dyn.getColumnValue(0));
        assertEquals("b_Child", ((Record) row2.dyn.getColumnValue(1)).getString("Child"));
    }

    private Record newNestedRecord(final Schema schema, final Schema.Entry parentEntry, final Schema childSchema,
            final String prefix) {
        final Record child = factory.newRecordBuilder(childSchema).withString("Child", prefix + "_Child").build();
        return factory.newRecordBuilder(schema)
                .withString("Id", prefix + "_Id")
                .withRecord(parentEntry, child)
                .build();
    }

    private Schema newStringSchema(final List<String> names) {
        final Schema.Builder builder = factory.newSchemaBuilder(Type.RECORD);
        names.forEach(n -> builder.withEntry(factory.newEntryBuilder().withName(n).withType(Type.STRING).build()));
        return builder.build();
    }

    private Record newStringRecord(final Schema schema, final String prefix) {
        final Record.Builder builder = factory.newRecordBuilder(schema);
        schema.getAllEntries().forEach(e -> builder.withString(e, prefix + "_" + e.getName()));
        return builder.build();
    }

    @Test
    void testLogicalType() {
        final Schema schema = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(factory.newEntryBuilder()
                        .withName("date1")
                        .withType(Type.DATETIME)
                        .withLogicalType(SchemaProperty.LogicalType.DATE)
                        .build())
                .withEntry(factory.newEntryBuilder()
                        .withName("time1")
                        .withType(Type.DATETIME)
                        .withLogicalType(SchemaProperty.LogicalType.TIME)
                        .build())
                .withEntry(factory.newEntryBuilder()
                        .withName("timestamp1")
                        .withType(Type.DATETIME)
                        .withLogicalType(SchemaProperty.LogicalType.TIMESTAMP)
                        .build())
                .withEntry(factory.newEntryBuilder()
                        .withName("date2")
                        .withType(Type.DATETIME)
                        .build())
                .build();
        final Date value = new Date();
        final Record record1 = factory
                .newRecordBuilder(schema)
                .withDateTime("date1", value)
                .withDateTime("time1", value)
                .withDateTime("timestamp1", value)
                .withDateTime("date2", value)
                .build();
        final DiRecordVisitor visitor1 = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final RowStruct3 rowStruct1 = (RowStruct3) visitor1.visit(record1);
        assertNotNull(rowStruct1);
        assertEquals(SchemaProperty.LogicalType.DATE.key(), rowStruct1.dyn.getColumnMetadata(0).getLogicalType());
        assertEquals(SchemaProperty.LogicalType.TIME.key(), rowStruct1.dyn.getColumnMetadata(1).getLogicalType());
        assertEquals(SchemaProperty.LogicalType.TIMESTAMP.key(), rowStruct1.dyn.getColumnMetadata(2).getLogicalType());
        assertNull(rowStruct1.dyn.getColumnMetadata(3).getLogicalType());
    }

    @Test
    void testSpecialNameAndDuplicatedNameForDynamic() {
        final Schema.Entry entry1 =
                factory.newEntryBuilder().withName("name1").withRawName("the$name").withType(Type.STRING).build();
        final Schema.Entry entry2 =
                factory.newEntryBuilder().withName("name2").withRawName("the$name").withType(Type.STRING).build();
        final Schema schemaAllSpecialName = factory.newSchemaBuilder(Type.RECORD)
                .withEntry(entry1)
                .withEntry(entry2)
                .withProp(SchemaProperty.ALLOW_SPECIAL_NAME, "true")
                .build();
        final Record record1 = factory
                .newRecordBuilder(schemaAllSpecialName)
                .with(entry1, "v1")
                .with(entry2, "v2")
                .build();
        final DiRecordVisitor visitor1 = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final RowStruct3 rowStruct1 = (RowStruct3) visitor1.visit(record1);
        assertNotNull(rowStruct1);
        assertEquals("the$name", rowStruct1.dyn.getColumnMetadata(0).getName());
        assertEquals("the$name", rowStruct1.dyn.getColumnMetadata(0).getDbName());
        assertEquals("the$name", rowStruct1.dyn.getColumnMetadata(1).getName());
        assertEquals("the$name", rowStruct1.dyn.getColumnMetadata(1).getDbName());
        assertEquals("v1", rowStruct1.dyn.getColumnValue(0));
        assertEquals("v2", rowStruct1.dyn.getColumnValue(1));
    }

    @Test
    void testConflictingSubRecord() {
        final Record record = factory
                .newRecordBuilder()
                .withString("id", "id01")
                .withString("name", "name01")
                .withRecord("createdBy", factory.newRecordBuilder()
                        .withString("id", "createdById01")
                        .withString("user", "createUser01")
                        .build())
                .withRecord("updatedBy", factory.newRecordBuilder()
                        .withString("id", "updatedById01")
                        .withString("user", "updateUser01")
                        .build())
                .build();
        //
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStructConflict.class, Collections.emptyMap());
        final RowStructConflict rowStruct = (RowStructConflict) visitor.visit(record);
        assertNotNull(rowStruct);
        assertEquals("name01", rowStruct.name);
        assertEquals("{\"id\":\"createdById01\",\"user\":\"createUser01\"}", rowStruct.createdBy.toString());
        assertInstanceOf(RecordImpl.class, rowStruct.createdBy);
        assertEquals("id01", rowStruct.id);
    }

    @Test
    void arrayWithRecords() {
        final Record record = factory.newRecordBuilder()
                .withArray(factory.newEntryBuilder()
                        .withName("field")
                        .withType(Type.ARRAY)
                        .withElementSchema(factory.newSchemaBuilder(Type.RECORD)
                                .withEntry(factory.newEntryBuilder().withName("id").withType(Type.DOUBLE).build())
                                .withEntry(factory.newEntryBuilder().withName("name").withType(Type.STRING).build())
                                .build())
                        .build(),
                        Arrays.asList(
                                factory.newRecordBuilder().withDouble("id", 1.0).withString("name", "paddle").build(),
                                factory.newRecordBuilder().withDouble("id", 2.0).withString("name", "pickle").build(),
                                factory.newRecordBuilder().withDouble("id", 3.0).withString("name", "scheme").build()))
                .build();

        final DiRecordVisitor visitor = new DiRecordVisitor(RowStructWithArrayRecord.class, Collections.emptyMap());
        final RowStructWithArrayRecord rowStruct = (RowStructWithArrayRecord) visitor.visit(record);
        assertNotNull(rowStruct);
        assertEquals(3, rowStruct.field.size());
        assertInstanceOf(Record.class, rowStruct.field.get(0));
        assertInstanceOf(Record.class, rowStruct.field.get(1));
        assertInstanceOf(Record.class, rowStruct.field.get(2));
        assertEquals(1.0, ((Record) rowStruct.field.get(0)).getDouble("id"));
        assertEquals("paddle", ((Record) rowStruct.field.get(0)).getString("name"));
        assertEquals(2.0, ((Record) rowStruct.field.get(1)).getDouble("id"));
        assertEquals("pickle", ((Record) rowStruct.field.get(1)).getString("name"));
        assertEquals(3.0, ((Record) rowStruct.field.get(2)).getDouble("id"));
        assertEquals("scheme", ((Record) rowStruct.field.get(2)).getString("name"));
    }

    @Test
    void documentWrongContent() {
        final Record record = factory
                .newRecordBuilder()
                .withString("id", ":testing:")
                .withString("name", NAME)
                .with(factory.newEntryBuilder()
                        .withName("document")
                        .withType(Type.STRING)
                        .withProp(STUDIO_TYPE, StudioTypes.DOCUMENT)
                        .build(), "wrong string")
                .build();
        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct.class, Collections.emptyMap());
        Assertions.assertThrows(IllegalStateException.class, () -> visitor.visit(record));
    }

    @Test
    void dynamicValuesArentOverwritten() {
        final String value1 = "value1";
        final String value2 = "value2";
        final String columnName = "name";

        final List<Record> records = Arrays.asList(
                factory.newRecordBuilder()
                        .withString(columnName, value1)
                        .build(),
                factory.newRecordBuilder()
                        .withString(columnName, value2)
                        .build());

        final DiRecordVisitor visitor = new DiRecordVisitor(RowStruct3.class, Collections.emptyMap());
        final List<RowStruct3> rows = records.stream()
                .map(visitor::visit)
                .map(RowStruct3.class::cast)
                .toList();
        Assertions.assertEquals(2, rows.size());
        rows.forEach(Assertions::assertNotNull);
        Assertions.assertEquals(value1, rows.get(0).dyn.getColumnValue(columnName));
        Assertions.assertEquals(value2, rows.get(1).dyn.getColumnValue(columnName));
    }

    public static class RowStruct2 implements routines.system.IPersistableRow {

        public String field1;

        public String meta1;

        public Object sub;

        @Override
        public void writeData(ObjectOutputStream objectOutputStream) {
        }

        @Override
        public void readData(ObjectInputStream objectInputStream) {
        }
    }

    public static class RowStruct3 implements routines.system.IPersistableRow {

        public Dynamic dyn;

        public Dynamic getDyn() {
            return dyn;
        }

        @Override
        public void writeData(ObjectOutputStream objectOutputStream) {
        }

        @Override
        public void readData(ObjectInputStream objectInputStream) {
        }
    }

    @Getter
    @ToString
    public static class RowStructConflict implements routines.system.IPersistableRow {

        public String id;

        public String name;

        public Object createdBy;

        @Override
        public void writeData(ObjectOutputStream objectOutputStream) {
        }

        @Override
        public void readData(ObjectInputStream objectInputStream) {
        }
    }

    @Getter
    @ToString
    public static class RowStructWithArrayRecord implements routines.system.IPersistableRow {

        public List field;

        @Override
        public void writeData(ObjectOutputStream objectOutputStream) {
        }

        @Override
        public void readData(ObjectInputStream objectInputStream) {
        }
    }
}