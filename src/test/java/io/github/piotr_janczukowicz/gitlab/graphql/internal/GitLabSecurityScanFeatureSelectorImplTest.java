package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabSecurityFeatureSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabSecurityScanFeatureSelectorImplTest {

    private static final String RESPONSE = "{" + "\"available\":true" + "," + "\"canEnableByMergeRequest\":true" + ","
            + "\"canUserConfigure\":true" + "," + "\"configurationPath\":\"x\"" + "," + "\"configured\":true" + ","
            + "\"metaInfoPath\":\"x\"" + "," + "\"onDemandAvailable\":true" + ","
            + "\"securityFeatures\":{\"anchor\": \"x\"}" + "," + "\"type\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabSecurityScanFeatureSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.available());
        values.add(selector.canEnableByMergeRequest());
        values.add(selector.canUserConfigure());
        values.add(selector.configurationPath());
        values.add(selector.configured());
        values.add(selector.metaInfoPath());
        values.add(selector.onDemandAvailable());
        values.add(selector.securityFeatures(GitLabSecurityFeatureSelector::anchor));
        values.add(selector.type());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabSecurityScanFeatureSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabSecurityScanFeatureSelectorImpl::new,
                GitLabSecurityScanFeatureSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly(true, true, true, "x", true, "x", true, "x", "x");
    }
}
