package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabDastScanTypeEnum;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@SuppressWarnings("deprecation")
@UnitTest
class GitLabDastScannerProfileSelectorImplTest {

    private static final String RESPONSE = "{" + "\"editPath\":\"x\"" + "," + "\"id\":\"x\"" + ","
            + "\"profileName\":\"x\"" + "," + "\"referencedInSecurityPolicies\":[\"x\"]" + ","
            + "\"scanType\":\"PASSIVE\"" + "," + "\"showDebugMessages\":true" + "," + "\"spiderTimeout\":1" + ","
            + "\"tagList\":[\"x\"]" + "," + "\"targetTimeout\":1" + "," + "\"useAjaxSpider\":true" + "}";

    private static List<Object> readWithArguments(final GitLabDastScannerProfileSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.editPath());
        values.add(selector.id());
        values.add(selector.profileName());
        values.add(selector.referencedInSecurityPolicies());
        values.add(selector.scanType());
        values.add(selector.showDebugMessages());
        values.add(selector.spiderTimeout());
        values.add(selector.tagList());
        values.add(selector.targetTimeout());
        values.add(selector.useAjaxSpider());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabDastScannerProfileSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabDastScannerProfileSelectorImpl::new,
                GitLabDastScannerProfileSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values)
                .containsExactly(
                        "x", "x", "x", List.of("x"), GitLabDastScanTypeEnum.PASSIVE, true, 1, List.of("x"), 1, true);
    }
}
