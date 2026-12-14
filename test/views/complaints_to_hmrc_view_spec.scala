/*
 * Copyright 2021 HM Revenue & Customs
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package views

import models.PageType
import play.twirl.api.{Html, HtmlFormat}
import views.behaviours.ViewBehaviours
import views.html.general.complaints_to_hmrc

class ComplaintsToHMRCViewSpec extends ViewBehaviours {

  val messageKeyPrefix = "complaints.hmrc"

  val serviceInfoContent: Option[Html] =
    Some(Html("<div>Service info content</div>"))

  def createView(): () => HtmlFormat.Appendable =
    () => complaints_to_hmrc.apply(
      PageType.ComplaintsToHMRC.name,
      frontendAppConfig
    )(messages)

  "Complaints to HMRC view" must {

    "contain heading ID" in {
      val doc = asDocument(createView()())

      doc.getElementsByTag("h1").attr("id") mustBe
        "page-title-complaints-to-hmrc"
    }

    "have the correct heading" in {
      val doc = asDocument(createView()())

      doc.getElementsByTag("h1").text() mustBe
        messages("complaints.hmrc.heading")
    }

    "have the correct description" in {
      val doc = asDocument(createView()())

      doc.text() must include(
        messages("complaints.hmrc.description")
      )
    }

    "have the service heading" in {
      val doc = asDocument(createView()())

      doc.text() must include(
        messages("complaints.hmrc.service.heading")
      )
    }

    "have all three service items" in {
      val doc = asDocument(createView()())

      doc.text() must include(
        messages("complaints.hmrc.service.item1")
      )

      doc.text() must include(
        messages("complaints.hmrc.service.item2")
      )

      doc.text() must include(
        messages("complaints.hmrc.service.item3")
      )
    }

    "have the appeal information" in {
      val doc = asDocument(createView()())

      doc.text() must include(
        messages("complaints.hmrc.appeal")
      )
    }

    "have the correct GOV.UK complaints link" in {
      val doc = asDocument(createView()())

      assertLinkByLinkText(
        doc,
        messages("complaints.hmrc.link"),
        "https://www.gov.uk/complain-about-hmrc"
      )
    }
  }
}
