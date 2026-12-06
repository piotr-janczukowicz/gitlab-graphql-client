package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOrganizationUserBadgeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"text\":\"x\"" + "," + "\"variant\":\"x\"" + "}";

    private static List<Object> readWithArguments(final GitLabOrganizationUserBadgeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.text());
        values.add(selector.variant());
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOrganizationUserBadgeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOrganizationUserBadgeSelectorImpl::new,
                GitLabOrganizationUserBadgeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x");
    }
}
