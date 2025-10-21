/*
 * XML Type:  InterBankRatesType
 * Namespace: http://www.cibeg.com/esb/financial/objects/v6.0/commontypes
 * Java type: com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType
 *
 * Automatically generated - do not modify.
 */
package com.cibeg.www.esb.financial.objects.v6_0.commontypes.impl;
/**
 * An XML InterBankRatesType(@http://www.cibeg.com/esb/financial/objects/v6.0/commontypes).
 *
 * This is a complex type.
 */
public class InterBankRatesTypeImpl extends org.apache.xmlbeans.impl.values.XmlComplexContentImpl implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType
{
    private static final long serialVersionUID = 1L;
    
    public InterBankRatesTypeImpl(org.apache.xmlbeans.SchemaType sType)
    {
        super(sType);
    }
    
    private static final javax.xml.namespace.QName RATETYPE$0 = 
        new javax.xml.namespace.QName("", "RateType");
    private static final javax.xml.namespace.QName FLOORRATE$2 = 
        new javax.xml.namespace.QName("", "FloorRate");
    private static final javax.xml.namespace.QName CONVENTION$4 = 
        new javax.xml.namespace.QName("", "Convention");
    private static final javax.xml.namespace.QName LOOKBACKTYPE$6 = 
        new javax.xml.namespace.QName("", "LookbackType");
    private static final javax.xml.namespace.QName LOOKBACKDAYS$8 = 
        new javax.xml.namespace.QName("", "LookbackDays");
    private static final javax.xml.namespace.QName CALCULATEMETHOD$10 = 
        new javax.xml.namespace.QName("", "CalculateMethod");
    private static final javax.xml.namespace.QName SPREADTREATMENT$12 = 
        new javax.xml.namespace.QName("", "SpreadTreatment");
    private static final javax.xml.namespace.QName MIGRATIONDATE$14 = 
        new javax.xml.namespace.QName("", "MigrationDate");
    private static final javax.xml.namespace.QName ADJACENTSPREAD$16 = 
        new javax.xml.namespace.QName("", "AdjacentSpread");
    private static final javax.xml.namespace.QName INTKEY$18 = 
        new javax.xml.namespace.QName("", "IntKey");
    private static final javax.xml.namespace.QName INTKEYDATE$20 = 
        new javax.xml.namespace.QName("", "IntKeyDate");
    private static final javax.xml.namespace.QName FLOORTYPE$22 = 
        new javax.xml.namespace.QName("", "FloorType");
    private static final javax.xml.namespace.QName LATESTLOOKBACKDAYS$24 = 
        new javax.xml.namespace.QName("", "LatestLookbackDays");
    private static final javax.xml.namespace.QName PIRATE$26 = 
        new javax.xml.namespace.QName("", "piRate");
    private static final javax.xml.namespace.QName DECIMAL$28 = 
        new javax.xml.namespace.QName("", "Decimal");
    private static final javax.xml.namespace.QName NEGATIVERATE$30 = 
        new javax.xml.namespace.QName("", "NegativeRate");
    
    
    /**
     * Gets the "RateType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType.Enum getRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATETYPE$0, 0);
            if (target == null)
            {
                return null;
            }
            return (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType.Enum)target.getEnumValue();
        }
    }
    
    /**
     * Gets (as xml) the "RateType" element
     */
    public com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType xgetRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType)get_store().find_element_user(RATETYPE$0, 0);
            return target;
        }
    }
    
    /**
     * True if has "RateType" element
     */
    public boolean isSetRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(RATETYPE$0) != 0;
        }
    }
    
    /**
     * Sets the "RateType" element
     */
    public void setRateType(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType.Enum rateType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(RATETYPE$0, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(RATETYPE$0);
            }
            target.setEnumValue(rateType);
        }
    }
    
    /**
     * Sets (as xml) the "RateType" element
     */
    public void xsetRateType(com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType rateType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType target = null;
            target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType)get_store().find_element_user(RATETYPE$0, 0);
            if (target == null)
            {
                target = (com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType)get_store().add_element_user(RATETYPE$0);
            }
            target.set(rateType);
        }
    }
    
    /**
     * Unsets the "RateType" element
     */
    public void unsetRateType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(RATETYPE$0, 0);
        }
    }
    
    /**
     * Gets the "FloorRate" element
     */
    public int getFloorRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLOORRATE$2, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "FloorRate" element
     */
    public org.apache.xmlbeans.XmlInt xgetFloorRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(FLOORRATE$2, 0);
            return target;
        }
    }
    
    /**
     * True if has "FloorRate" element
     */
    public boolean isSetFloorRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FLOORRATE$2) != 0;
        }
    }
    
    /**
     * Sets the "FloorRate" element
     */
    public void setFloorRate(int floorRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLOORRATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLOORRATE$2);
            }
            target.setIntValue(floorRate);
        }
    }
    
    /**
     * Sets (as xml) the "FloorRate" element
     */
    public void xsetFloorRate(org.apache.xmlbeans.XmlInt floorRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(FLOORRATE$2, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(FLOORRATE$2);
            }
            target.set(floorRate);
        }
    }
    
    /**
     * Unsets the "FloorRate" element
     */
    public void unsetFloorRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FLOORRATE$2, 0);
        }
    }
    
    /**
     * Gets the "Convention" element
     */
    public java.lang.String getConvention()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONVENTION$4, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "Convention" element
     */
    public org.apache.xmlbeans.XmlString xgetConvention()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONVENTION$4, 0);
            return target;
        }
    }
    
    /**
     * True if has "Convention" element
     */
    public boolean isSetConvention()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CONVENTION$4) != 0;
        }
    }
    
    /**
     * Sets the "Convention" element
     */
    public void setConvention(java.lang.String convention)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CONVENTION$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CONVENTION$4);
            }
            target.setStringValue(convention);
        }
    }
    
    /**
     * Sets (as xml) the "Convention" element
     */
    public void xsetConvention(org.apache.xmlbeans.XmlString convention)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CONVENTION$4, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CONVENTION$4);
            }
            target.set(convention);
        }
    }
    
    /**
     * Unsets the "Convention" element
     */
    public void unsetConvention()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CONVENTION$4, 0);
        }
    }
    
    /**
     * Gets the "LookbackType" element
     */
    public java.lang.String getLookbackType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOOKBACKTYPE$6, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "LookbackType" element
     */
    public org.apache.xmlbeans.XmlString xgetLookbackType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOOKBACKTYPE$6, 0);
            return target;
        }
    }
    
    /**
     * True if has "LookbackType" element
     */
    public boolean isSetLookbackType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOOKBACKTYPE$6) != 0;
        }
    }
    
    /**
     * Sets the "LookbackType" element
     */
    public void setLookbackType(java.lang.String lookbackType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOOKBACKTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOOKBACKTYPE$6);
            }
            target.setStringValue(lookbackType);
        }
    }
    
    /**
     * Sets (as xml) the "LookbackType" element
     */
    public void xsetLookbackType(org.apache.xmlbeans.XmlString lookbackType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(LOOKBACKTYPE$6, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(LOOKBACKTYPE$6);
            }
            target.set(lookbackType);
        }
    }
    
    /**
     * Unsets the "LookbackType" element
     */
    public void unsetLookbackType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOOKBACKTYPE$6, 0);
        }
    }
    
    /**
     * Gets the "LookbackDays" element
     */
    public int getLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOOKBACKDAYS$8, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "LookbackDays" element
     */
    public org.apache.xmlbeans.XmlInt xgetLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(LOOKBACKDAYS$8, 0);
            return target;
        }
    }
    
    /**
     * True if has "LookbackDays" element
     */
    public boolean isSetLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LOOKBACKDAYS$8) != 0;
        }
    }
    
    /**
     * Sets the "LookbackDays" element
     */
    public void setLookbackDays(int lookbackDays)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LOOKBACKDAYS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LOOKBACKDAYS$8);
            }
            target.setIntValue(lookbackDays);
        }
    }
    
    /**
     * Sets (as xml) the "LookbackDays" element
     */
    public void xsetLookbackDays(org.apache.xmlbeans.XmlInt lookbackDays)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(LOOKBACKDAYS$8, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(LOOKBACKDAYS$8);
            }
            target.set(lookbackDays);
        }
    }
    
    /**
     * Unsets the "LookbackDays" element
     */
    public void unsetLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LOOKBACKDAYS$8, 0);
        }
    }
    
    /**
     * Gets the "CalculateMethod" element
     */
    public java.lang.String getCalculateMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCULATEMETHOD$10, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "CalculateMethod" element
     */
    public org.apache.xmlbeans.XmlString xgetCalculateMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CALCULATEMETHOD$10, 0);
            return target;
        }
    }
    
    /**
     * True if has "CalculateMethod" element
     */
    public boolean isSetCalculateMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(CALCULATEMETHOD$10) != 0;
        }
    }
    
    /**
     * Sets the "CalculateMethod" element
     */
    public void setCalculateMethod(java.lang.String calculateMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(CALCULATEMETHOD$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(CALCULATEMETHOD$10);
            }
            target.setStringValue(calculateMethod);
        }
    }
    
    /**
     * Sets (as xml) the "CalculateMethod" element
     */
    public void xsetCalculateMethod(org.apache.xmlbeans.XmlString calculateMethod)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(CALCULATEMETHOD$10, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(CALCULATEMETHOD$10);
            }
            target.set(calculateMethod);
        }
    }
    
    /**
     * Unsets the "CalculateMethod" element
     */
    public void unsetCalculateMethod()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(CALCULATEMETHOD$10, 0);
        }
    }
    
    /**
     * Gets the "SpreadTreatment" element
     */
    public java.lang.String getSpreadTreatment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPREADTREATMENT$12, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "SpreadTreatment" element
     */
    public org.apache.xmlbeans.XmlString xgetSpreadTreatment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SPREADTREATMENT$12, 0);
            return target;
        }
    }
    
    /**
     * True if has "SpreadTreatment" element
     */
    public boolean isSetSpreadTreatment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(SPREADTREATMENT$12) != 0;
        }
    }
    
    /**
     * Sets the "SpreadTreatment" element
     */
    public void setSpreadTreatment(java.lang.String spreadTreatment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(SPREADTREATMENT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(SPREADTREATMENT$12);
            }
            target.setStringValue(spreadTreatment);
        }
    }
    
    /**
     * Sets (as xml) the "SpreadTreatment" element
     */
    public void xsetSpreadTreatment(org.apache.xmlbeans.XmlString spreadTreatment)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(SPREADTREATMENT$12, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(SPREADTREATMENT$12);
            }
            target.set(spreadTreatment);
        }
    }
    
    /**
     * Unsets the "SpreadTreatment" element
     */
    public void unsetSpreadTreatment()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(SPREADTREATMENT$12, 0);
        }
    }
    
    /**
     * Gets the "MigrationDate" element
     */
    public java.util.Calendar getMigrationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIGRATIONDATE$14, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "MigrationDate" element
     */
    public org.apache.xmlbeans.XmlDate xgetMigrationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(MIGRATIONDATE$14, 0);
            return target;
        }
    }
    
    /**
     * True if has "MigrationDate" element
     */
    public boolean isSetMigrationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(MIGRATIONDATE$14) != 0;
        }
    }
    
    /**
     * Sets the "MigrationDate" element
     */
    public void setMigrationDate(java.util.Calendar migrationDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(MIGRATIONDATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(MIGRATIONDATE$14);
            }
            target.setCalendarValue(migrationDate);
        }
    }
    
    /**
     * Sets (as xml) the "MigrationDate" element
     */
    public void xsetMigrationDate(org.apache.xmlbeans.XmlDate migrationDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(MIGRATIONDATE$14, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(MIGRATIONDATE$14);
            }
            target.set(migrationDate);
        }
    }
    
    /**
     * Unsets the "MigrationDate" element
     */
    public void unsetMigrationDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(MIGRATIONDATE$14, 0);
        }
    }
    
    /**
     * Gets the "AdjacentSpread" element
     */
    public int getAdjacentSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADJACENTSPREAD$16, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "AdjacentSpread" element
     */
    public org.apache.xmlbeans.XmlInt xgetAdjacentSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(ADJACENTSPREAD$16, 0);
            return target;
        }
    }
    
    /**
     * True if has "AdjacentSpread" element
     */
    public boolean isSetAdjacentSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(ADJACENTSPREAD$16) != 0;
        }
    }
    
    /**
     * Sets the "AdjacentSpread" element
     */
    public void setAdjacentSpread(int adjacentSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(ADJACENTSPREAD$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(ADJACENTSPREAD$16);
            }
            target.setIntValue(adjacentSpread);
        }
    }
    
    /**
     * Sets (as xml) the "AdjacentSpread" element
     */
    public void xsetAdjacentSpread(org.apache.xmlbeans.XmlInt adjacentSpread)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(ADJACENTSPREAD$16, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(ADJACENTSPREAD$16);
            }
            target.set(adjacentSpread);
        }
    }
    
    /**
     * Unsets the "AdjacentSpread" element
     */
    public void unsetAdjacentSpread()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(ADJACENTSPREAD$16, 0);
        }
    }
    
    /**
     * Gets the "IntKey" element
     */
    public int getIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTKEY$18, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntKey" element
     */
    public org.apache.xmlbeans.XmlInt xgetIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(INTKEY$18, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntKey" element
     */
    public boolean isSetIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTKEY$18) != 0;
        }
    }
    
    /**
     * Sets the "IntKey" element
     */
    public void setIntKey(int intKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTKEY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTKEY$18);
            }
            target.setIntValue(intKey);
        }
    }
    
    /**
     * Sets (as xml) the "IntKey" element
     */
    public void xsetIntKey(org.apache.xmlbeans.XmlInt intKey)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(INTKEY$18, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(INTKEY$18);
            }
            target.set(intKey);
        }
    }
    
    /**
     * Unsets the "IntKey" element
     */
    public void unsetIntKey()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTKEY$18, 0);
        }
    }
    
    /**
     * Gets the "IntKeyDate" element
     */
    public java.util.Calendar getIntKeyDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTKEYDATE$20, 0);
            if (target == null)
            {
                return null;
            }
            return target.getCalendarValue();
        }
    }
    
    /**
     * Gets (as xml) the "IntKeyDate" element
     */
    public org.apache.xmlbeans.XmlDate xgetIntKeyDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(INTKEYDATE$20, 0);
            return target;
        }
    }
    
    /**
     * True if has "IntKeyDate" element
     */
    public boolean isSetIntKeyDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(INTKEYDATE$20) != 0;
        }
    }
    
    /**
     * Sets the "IntKeyDate" element
     */
    public void setIntKeyDate(java.util.Calendar intKeyDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(INTKEYDATE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(INTKEYDATE$20);
            }
            target.setCalendarValue(intKeyDate);
        }
    }
    
    /**
     * Sets (as xml) the "IntKeyDate" element
     */
    public void xsetIntKeyDate(org.apache.xmlbeans.XmlDate intKeyDate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDate target = null;
            target = (org.apache.xmlbeans.XmlDate)get_store().find_element_user(INTKEYDATE$20, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDate)get_store().add_element_user(INTKEYDATE$20);
            }
            target.set(intKeyDate);
        }
    }
    
    /**
     * Unsets the "IntKeyDate" element
     */
    public void unsetIntKeyDate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(INTKEYDATE$20, 0);
        }
    }
    
    /**
     * Gets the "FloorType" element
     */
    public java.lang.String getFloorType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLOORTYPE$22, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "FloorType" element
     */
    public org.apache.xmlbeans.XmlString xgetFloorType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FLOORTYPE$22, 0);
            return target;
        }
    }
    
    /**
     * True if has "FloorType" element
     */
    public boolean isSetFloorType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(FLOORTYPE$22) != 0;
        }
    }
    
    /**
     * Sets the "FloorType" element
     */
    public void setFloorType(java.lang.String floorType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(FLOORTYPE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(FLOORTYPE$22);
            }
            target.setStringValue(floorType);
        }
    }
    
    /**
     * Sets (as xml) the "FloorType" element
     */
    public void xsetFloorType(org.apache.xmlbeans.XmlString floorType)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(FLOORTYPE$22, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(FLOORTYPE$22);
            }
            target.set(floorType);
        }
    }
    
    /**
     * Unsets the "FloorType" element
     */
    public void unsetFloorType()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(FLOORTYPE$22, 0);
        }
    }
    
    /**
     * Gets the "LatestLookbackDays" element
     */
    public int getLatestLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTLOOKBACKDAYS$24, 0);
            if (target == null)
            {
                return 0;
            }
            return target.getIntValue();
        }
    }
    
    /**
     * Gets (as xml) the "LatestLookbackDays" element
     */
    public org.apache.xmlbeans.XmlInt xgetLatestLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(LATESTLOOKBACKDAYS$24, 0);
            return target;
        }
    }
    
    /**
     * True if has "LatestLookbackDays" element
     */
    public boolean isSetLatestLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(LATESTLOOKBACKDAYS$24) != 0;
        }
    }
    
    /**
     * Sets the "LatestLookbackDays" element
     */
    public void setLatestLookbackDays(int latestLookbackDays)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(LATESTLOOKBACKDAYS$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(LATESTLOOKBACKDAYS$24);
            }
            target.setIntValue(latestLookbackDays);
        }
    }
    
    /**
     * Sets (as xml) the "LatestLookbackDays" element
     */
    public void xsetLatestLookbackDays(org.apache.xmlbeans.XmlInt latestLookbackDays)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlInt target = null;
            target = (org.apache.xmlbeans.XmlInt)get_store().find_element_user(LATESTLOOKBACKDAYS$24, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlInt)get_store().add_element_user(LATESTLOOKBACKDAYS$24);
            }
            target.set(latestLookbackDays);
        }
    }
    
    /**
     * Unsets the "LatestLookbackDays" element
     */
    public void unsetLatestLookbackDays()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(LATESTLOOKBACKDAYS$24, 0);
        }
    }
    
    /**
     * Gets the "piRate" element
     */
    public boolean getPiRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PIRATE$26, 0);
            if (target == null)
            {
                return false;
            }
            return target.getBooleanValue();
        }
    }
    
    /**
     * Gets (as xml) the "piRate" element
     */
    public org.apache.xmlbeans.XmlBoolean xgetPiRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PIRATE$26, 0);
            return target;
        }
    }
    
    /**
     * True if has "piRate" element
     */
    public boolean isSetPiRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(PIRATE$26) != 0;
        }
    }
    
    /**
     * Sets the "piRate" element
     */
    public void setPiRate(boolean piRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(PIRATE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(PIRATE$26);
            }
            target.setBooleanValue(piRate);
        }
    }
    
    /**
     * Sets (as xml) the "piRate" element
     */
    public void xsetPiRate(org.apache.xmlbeans.XmlBoolean piRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlBoolean target = null;
            target = (org.apache.xmlbeans.XmlBoolean)get_store().find_element_user(PIRATE$26, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlBoolean)get_store().add_element_user(PIRATE$26);
            }
            target.set(piRate);
        }
    }
    
    /**
     * Unsets the "piRate" element
     */
    public void unsetPiRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(PIRATE$26, 0);
        }
    }
    
    /**
     * Gets the "Decimal" element
     */
    public java.math.BigDecimal getDecimal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECIMAL$28, 0);
            if (target == null)
            {
                return null;
            }
            return target.getBigDecimalValue();
        }
    }
    
    /**
     * Gets (as xml) the "Decimal" element
     */
    public org.apache.xmlbeans.XmlDecimal xgetDecimal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(DECIMAL$28, 0);
            return target;
        }
    }
    
    /**
     * True if has "Decimal" element
     */
    public boolean isSetDecimal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(DECIMAL$28) != 0;
        }
    }
    
    /**
     * Sets the "Decimal" element
     */
    public void setDecimal(java.math.BigDecimal decimal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(DECIMAL$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(DECIMAL$28);
            }
            target.setBigDecimalValue(decimal);
        }
    }
    
    /**
     * Sets (as xml) the "Decimal" element
     */
    public void xsetDecimal(org.apache.xmlbeans.XmlDecimal decimal)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlDecimal target = null;
            target = (org.apache.xmlbeans.XmlDecimal)get_store().find_element_user(DECIMAL$28, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlDecimal)get_store().add_element_user(DECIMAL$28);
            }
            target.set(decimal);
        }
    }
    
    /**
     * Unsets the "Decimal" element
     */
    public void unsetDecimal()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(DECIMAL$28, 0);
        }
    }
    
    /**
     * Gets the "NegativeRate" element
     */
    public java.lang.String getNegativeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEGATIVERATE$30, 0);
            if (target == null)
            {
                return null;
            }
            return target.getStringValue();
        }
    }
    
    /**
     * Gets (as xml) the "NegativeRate" element
     */
    public org.apache.xmlbeans.XmlString xgetNegativeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NEGATIVERATE$30, 0);
            return target;
        }
    }
    
    /**
     * True if has "NegativeRate" element
     */
    public boolean isSetNegativeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            return get_store().count_elements(NEGATIVERATE$30) != 0;
        }
    }
    
    /**
     * Sets the "NegativeRate" element
     */
    public void setNegativeRate(java.lang.String negativeRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.SimpleValue target = null;
            target = (org.apache.xmlbeans.SimpleValue)get_store().find_element_user(NEGATIVERATE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.SimpleValue)get_store().add_element_user(NEGATIVERATE$30);
            }
            target.setStringValue(negativeRate);
        }
    }
    
    /**
     * Sets (as xml) the "NegativeRate" element
     */
    public void xsetNegativeRate(org.apache.xmlbeans.XmlString negativeRate)
    {
        synchronized (monitor())
        {
            check_orphaned();
            org.apache.xmlbeans.XmlString target = null;
            target = (org.apache.xmlbeans.XmlString)get_store().find_element_user(NEGATIVERATE$30, 0);
            if (target == null)
            {
                target = (org.apache.xmlbeans.XmlString)get_store().add_element_user(NEGATIVERATE$30);
            }
            target.set(negativeRate);
        }
    }
    
    /**
     * Unsets the "NegativeRate" element
     */
    public void unsetNegativeRate()
    {
        synchronized (monitor())
        {
            check_orphaned();
            get_store().remove_element(NEGATIVERATE$30, 0);
        }
    }
    /**
     * An XML RateType(@).
     *
     * This is an atomic type that is a restriction of com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType$RateType.
     */
    public static class RateTypeImpl extends org.apache.xmlbeans.impl.values.JavaStringEnumerationHolderEx implements com.cibeg.www.esb.financial.objects.v6_0.commontypes.InterBankRatesType.RateType
    {
        private static final long serialVersionUID = 1L;
        
        public RateTypeImpl(org.apache.xmlbeans.SchemaType sType)
        {
            super(sType, false);
        }
        
        protected RateTypeImpl(org.apache.xmlbeans.SchemaType sType, boolean b)
        {
            super(sType, b);
        }
    }
}
