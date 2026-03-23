#!/bin/bash
echo "==============================="
echo "  Running REGRESSION Tests"
echo "==============================="
mvn clean test -DsuiteXmlFile=testng-regression.xml
echo ""
echo "Test results available in: test-results/"
