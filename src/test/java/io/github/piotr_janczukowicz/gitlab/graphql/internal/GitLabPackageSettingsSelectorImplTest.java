package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabPackageSettingsSelectorImplTest {

    private static final String RESPONSE = "{" + "\"auditEventsEnabled\":true" + ","
            + "\"genericDuplicateExceptionRegex\":\"x\"" + "," + "\"genericDuplicatesAllowed\":true" + ","
            + "\"lockMavenPackageRequestsForwarding\":true" + "," + "\"lockNpmPackageRequestsForwarding\":true" + ","
            + "\"lockPypiPackageRequestsForwarding\":true" + "," + "\"lockRubygemsPackageRequestsForwarding\":true"
            + "," + "\"mavenDuplicateExceptionRegex\":\"x\"" + "," + "\"mavenDuplicatesAllowed\":true" + ","
            + "\"mavenPackageRequestsForwarding\":true" + "," + "\"mavenPackageRequestsForwardingLocked\":true" + ","
            + "\"npmPackageRequestsForwarding\":true" + "," + "\"npmPackageRequestsForwardingLocked\":true" + ","
            + "\"nugetDuplicateExceptionRegex\":\"x\"" + "," + "\"nugetDuplicatesAllowed\":true" + ","
            + "\"nugetSymbolServerEnabled\":true" + "," + "\"pypiPackageRequestsForwarding\":true" + ","
            + "\"pypiPackageRequestsForwardingLocked\":true" + "," + "\"rubygemsDuplicateExceptionRegex\":\"x\"" + ","
            + "\"rubygemsDuplicatesAllowed\":true" + "," + "\"rubygemsPackageRequestsForwarding\":true" + ","
            + "\"rubygemsPackageRequestsForwardingLocked\":true" + ","
            + "\"terraformModuleDuplicateExceptionRegex\":\"x\"" + "," + "\"terraformModuleDuplicatesAllowed\":true"
            + "}";

    private static List<Object> readWithArguments(final GitLabPackageSettingsSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.auditEventsEnabled());
        values.add(selector.genericDuplicateExceptionRegex());
        values.add(selector.genericDuplicatesAllowed());
        values.add(selector.lockMavenPackageRequestsForwarding());
        values.add(selector.lockNpmPackageRequestsForwarding());
        values.add(selector.lockPypiPackageRequestsForwarding());
        values.add(selector.lockRubygemsPackageRequestsForwarding());
        values.add(selector.mavenDuplicateExceptionRegex());
        values.add(selector.mavenDuplicatesAllowed());
        values.add(selector.mavenPackageRequestsForwarding());
        values.add(selector.mavenPackageRequestsForwardingLocked());
        values.add(selector.npmPackageRequestsForwarding());
        values.add(selector.npmPackageRequestsForwardingLocked());
        values.add(selector.nugetDuplicateExceptionRegex());
        values.add(selector.nugetDuplicatesAllowed());
        values.add(selector.nugetSymbolServerEnabled());
        values.add(selector.pypiPackageRequestsForwarding());
        values.add(selector.pypiPackageRequestsForwardingLocked());
        values.add(selector.rubygemsDuplicateExceptionRegex());
        values.add(selector.rubygemsDuplicatesAllowed());
        values.add(selector.rubygemsPackageRequestsForwarding());
        values.add(selector.rubygemsPackageRequestsForwardingLocked());
        values.add(selector.terraformModuleDuplicateExceptionRegex());
        values.add(selector.terraformModuleDuplicatesAllowed());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabPackageSettingsSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabPackageSettingsSelectorImpl::new,
                GitLabPackageSettingsSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        true, "x", true, true, true, true, true, "x", true, true, true, true, true, "x", true, true,
                        true, true, "x", true, true, true, "x", true);
    }
}
