package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabGroupNamespaceMetadataSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespaceMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"groupId\":\"x\"" + "," + "\"initialSort\":\"x\"" + "," + "\"isIssueRepositioningDisabled\":true"
                    + "," + "\"maxAttachmentSize\":\"x\"" + "," + "\"showNewWorkItem\":true" + ","
                    + "\"timeTrackingLimitToHours\":true" + "," + "\"__typename\":\"GroupNamespaceMetadata\"" + "}";

    private static List<Object> readWithArguments(final GitLabNamespaceMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.groupId());
        values.add(selector.initialSort());
        values.add(selector.isIssueRepositioningDisabled());
        values.add(selector.maxAttachmentSize());
        values.add(selector.showNewWorkItem());
        values.add(selector.timeTrackingLimitToHours());
        values.add(
                selector.on(GitLabGroupNamespaceMetadataSelector.class, GitLabGroupNamespaceMetadataSelector::groupId));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabNamespaceMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabNamespaceMetadataSelectorImpl::new,
                GitLabNamespaceMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", true, "x", true, true, "x");
    }
}
