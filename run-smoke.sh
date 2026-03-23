#!/bin/bash
echo "==============================="
echo "  Running SMOKE Tests"
echo "==============================="
mvn clean test -DsuiteXmlFile=testng-smoke.xml
echo ""
echo "Test results available in: test-results/"
