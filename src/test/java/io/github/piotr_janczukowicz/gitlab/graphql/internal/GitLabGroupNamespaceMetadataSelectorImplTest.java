package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupNamespaceMetadataSelectorImplTest {

    private static final String RESPONSE =
            "{" + "\"groupId\":\"x\"" + "," + "\"hasProjects\":true" + "," + "\"initialSort\":\"x\"" + ","
                    + "\"isIssueRepositioningDisabled\":true" + "," + "\"maxAttachmentSize\":\"x\"" + ","
                    + "\"showNewWorkItem\":true" + "," + "\"timeTrackingLimitToHours\":true" + "}";

    private static List<Object> readWithArguments(final GitLabGroupNamespaceMetadataSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.groupId());
        values.add(selector.hasProjects());
        values.add(selector.initialSort());
        values.add(selector.isIssueRepositioningDisabled());
        values.add(selector.maxAttachmentSize());
        values.add(selector.showNewWorkItem());
        values.add(selector.timeTrackingLimitToHours());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabGroupNamespaceMetadataSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabGroupNamespaceMetadataSelectorImpl::new,
                GitLabGroupNamespaceMetadataSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", true, "x", true, "x", true, true);
    }
}
