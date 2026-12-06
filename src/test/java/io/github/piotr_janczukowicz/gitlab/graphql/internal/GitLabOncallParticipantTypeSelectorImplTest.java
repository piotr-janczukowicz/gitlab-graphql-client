package io.github.piotr_janczukowicz.gitlab.graphql.internal;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.graphql.model.GitLabUserCoreSelector;
import io.github.piotr_janczukowicz.graphql.internal.SelectorReads;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabOncallParticipantTypeSelectorImplTest {

    private static final String RESPONSE = "{" + "\"colorPalette\":\"x\"" + "," + "\"colorWeight\":\"x\"" + ","
            + "\"id\":\"x\"" + "," + "\"user\":{\"active\": true}" + "}";

    private static List<Object> readWithArguments(final GitLabOncallParticipantTypeSelectorImpl selector) {
        final List<Object> values = new ArrayList<>();
        values.add(selector.colorPalette());
        values.add(selector.colorWeight());
        values.add(selector.id());
        values.add(selector.user(GitLabUserCoreSelector::active));
        return values;
    }

    @Test
    void read_shouldMapEveryField_whenTheResponseHasAllValues() {
        final GitLabOncallParticipantTypeSelectorImpl selector = SelectorReads.readMapped(
                RESPONSE,
                GitLabOncallParticipantTypeSelectorImpl::new,
                GitLabOncallParticipantTypeSelectorImplTest::readWithArguments);

        final List<Object> values = readWithArguments(selector);

        assertThat(values).containsExactly("x", "x", "x", true);
    }
}
